/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package dev.tgv.aegisauth.paper;

import io.papermc.paper.event.player.AsyncPlayerSpawnLocationEvent;
import net.kyori.adventure.text.Component;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import dev.tgv.aegisauth.common.config.ConfigurationKeys;

/**
 * Selects the join world using Paper's async spawn location event (Paper 1.21.9+).
 * <p>
 * The event fires during the configuration phase, before the player entity exists,
 * so identity is taken from the connection profile and disconnects go through the
 * connection. Registered instead of {@link SpawnLocationListener} when this event
 * is present on the server.
 */
public class AsyncSpawnLocationListener implements Listener {

    private final PaperAegisAuth plugin;
    private final PaperListeners listeners;

    public AsyncSpawnLocationListener(PaperAegisAuth plugin, PaperListeners listeners) {
        this.plugin = plugin;
        this.listeners = listeners;
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void chooseWorld(AsyncPlayerSpawnLocationEvent event) {
        var connection = event.getConnection();
        var profile = connection.getProfile();
        var uuid = profile.getUniqueId();

        var ip = listeners.getIpCache().getIfPresent(uuid);
        if (ip == null) {
            connection.disconnect(Component.text("Internal error, please try again later."));
            return;
        }

        // No player entity exists yet, so identity comes from the profile.
        // Paper's platform handle always reports a null virtual host; pass null for parity.
        var world = listeners.chooseServer(null, uuid, profile.getName(), null, ip, listeners.getReadOnlyUserCache().getIfPresent(uuid));

        listeners.getIpCache().invalidate(uuid);
        listeners.getSpawnLocationCache().invalidate(uuid);

        if (world.value() == null) {
            connection.disconnect(plugin.getMessages().getMessage("kick-no-" + (world.key() ? "lobby" : "limbo")));
        } else {
            // The sync handler patches up players that joined dead; there is no player entity
            // during the configuration phase, so let the vanilla respawn flow handle that case.
            if (!event.isNewPlayer() && !plugin.getConfiguration().get(ConfigurationKeys.LIMBO).contains(event.getSpawnLocation().getWorld().getName())) {
                if (plugin.getConfiguration().get(ConfigurationKeys.LIMBO).contains(world.value().getName())) {
                    listeners.getSpawnLocationCache().put(uuid, event.getSpawnLocation());
                } else {
                    return;
                }
            }

            event.setSpawnLocation(world.value().getSpawnLocation());
        }
    }
}
