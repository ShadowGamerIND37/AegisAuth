/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package xyz.kyngs.aegisauth.common.database;

import xyz.kyngs.aegisauth.api.database.ReadWriteDatabaseProvider;
import xyz.kyngs.aegisauth.api.database.connector.DatabaseConnector;
import xyz.kyngs.aegisauth.common.AuthenticAegisAuth;

public abstract class AuthenticDatabaseProvider<C extends DatabaseConnector<?, ?>> implements ReadWriteDatabaseProvider {

    protected final C connector;
    protected final AuthenticAegisAuth<?, ?> plugin;

    protected AuthenticDatabaseProvider(C connector, AuthenticAegisAuth<?, ?> plugin) {
        this.connector = connector;
        this.plugin = plugin;
    }

    public void validateSchema() {
    }

}
