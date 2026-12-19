/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package dev.tgv.aegisauth.paper;

import net.kyori.adventure.text.Component;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.spigotmc.event.player.PlayerSpawnLocationEvent;
import dev.tgv.aegisauth.common.config.ConfigurationKeys;

/**
 * Selects the join world using the synchronous spawn location event.
 * <p>
 * Only registered when {@code io.papermc.paper.event.player.AsyncPlayerSpawnLocationEvent}
 * is unavailable (Paper &lt; 1.21.9 and plain Spigot). Newer Paper servers register
 * {@link AsyncSpawnLocationListener} instead, which avoids the deprecation warning
 * and the early player creation side effects of this event.
 */
public class SpawnLocationListener implements Listener {

    private final PaperAegisAuth plugin;
    private final PaperListeners listeners;

    public SpawnLocationListener(PaperAegisAuth plugin, PaperListeners listeners) {
        this.plugin = plugin;
        this.listeners = listeners;
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void chooseWorld(PlayerSpawnLocationEvent event) {
        var uuid = event.getPlayer().getUniqueId();
        var ip = listeners.getIpCache().getIfPresent(uuid);
        if (ip == null) {
            event.getPlayer().kick(Component.text("Internal error, please try again later."));
            return;
        }
        var world = listeners.chooseServer(event.getPlayer(), ip, listeners.getReadOnlyUserCache().getIfPresent(uuid));
        listeners.getIpCache().invalidate(uuid);
        listeners.getSpawnLocationCache().invalidate(uuid);
        if (world.value() == null) {
            event.getPlayer().kick(plugin.getMessages().getMessage("kick-no-" + (world.key() ? "lobby" : "limbo")));
        } else {
            if (event.getPlayer().getHealth() == 0) {
                //Fixes bug where player is dead when logging in
                event.getPlayer().setHealth(event.getPlayer().getMaxHealth());
                var bed = event.getPlayer().getBedSpawnLocation();
                event.setSpawnLocation(bed == null ? world.value().getSpawnLocation() : bed);
            }
            //This is terrible, but should work
            if (event.getPlayer().hasPlayedBefore() && !plugin.getConfiguration().get(ConfigurationKeys.LIMBO).contains(event.getSpawnLocation().getWorld().getName())) {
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
