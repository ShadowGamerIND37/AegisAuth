/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package xyz.kyngs.aegisauth.common.config.migrate.config;

import xyz.kyngs.aegisauth.api.Logger;
import xyz.kyngs.aegisauth.common.config.ConfigurateHelper;
import xyz.kyngs.aegisauth.common.config.migrate.ConfigurationMigrator;

public class SixthConfigurationMigrator implements ConfigurationMigrator {
    @Override
    public void migrate(ConfigurateHelper helper, Logger logger) {
        var allowedCommands = helper.getStringList("allowed-commands-while-unauthorized");

        allowedCommands.add("resetpassword");
        allowedCommands.add("confirmpasswordreset");

        helper.set("allowed-commands-while-unauthorized", allowedCommands);
    }
}
