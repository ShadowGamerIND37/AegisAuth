/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package xyz.kyngs.aegisauth.common.config.migrate.config;

import xyz.kyngs.aegisauth.api.Logger;
import xyz.kyngs.aegisauth.common.config.ConfigurateHelper;
import xyz.kyngs.aegisauth.common.config.migrate.ConfigurationMigrator;

public class NinthConfigurationMigrator implements ConfigurationMigrator {
    @Override
    public void migrate(ConfigurateHelper helper, Logger logger) {
        var type = helper.getString("database.type");

        // The database types of previous versions of the plugin have been renamed.
        // The migration type is intentionally left untouched, the legacy IDs are still registered for migrating from old databases.
        if (type != null && type.startsWith("librelogin-")) {
            helper.set("database.type", type.replace("librelogin-", "aegisauth-"));
        }
    }
}
