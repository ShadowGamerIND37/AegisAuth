/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package xyz.kyngs.aegisauth.bungeecord;

import net.byteflux.libby.BungeeLibraryManager;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Plugin;
import xyz.kyngs.aegisauth.api.provider.AegisAuthProvider;

public class BungeeCordBootstrap extends Plugin implements AegisAuthProvider<ProxiedPlayer, ServerInfo> {

    private BungeeCordAegisAuth aegisAuth;

    @Override
    public void onLoad() {
        var libraryManager = new BungeeLibraryManager(this);

        getLogger().info("Loading libraries...");

        libraryManager.configureFromJSON();

        aegisAuth = new BungeeCordAegisAuth(this);
    }

    @Override
    public void onEnable() {
        aegisAuth.enable();
    }

    @Override
    public void onDisable() {
        aegisAuth.disable();
    }

    @Override
    public BungeeCordAegisAuth getAegisAuth() {
        return aegisAuth;
    }

}
