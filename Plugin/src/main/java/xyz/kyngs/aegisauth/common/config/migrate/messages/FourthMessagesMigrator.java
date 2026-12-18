/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package xyz.kyngs.aegisauth.common.config.migrate.messages;

import org.spongepowered.configurate.CommentedConfigurationNode;
import org.spongepowered.configurate.serialize.SerializationException;
import xyz.kyngs.aegisauth.api.Logger;
import xyz.kyngs.aegisauth.common.config.ConfigurateHelper;
import xyz.kyngs.aegisauth.common.config.migrate.ConfigurationMigrator;

public class FourthMessagesMigrator implements ConfigurationMigrator {
    @Override
    public void migrate(ConfigurateHelper helper, Logger logger) {
        replaceBrand(helper.configuration());
    }

    private void replaceBrand(CommentedConfigurationNode node) {
        try {
            if (node.isMap()) {
                node.childrenMap().forEach((key, child) -> replaceBrand(child));
            } else if (node.isList()) {
                var list = node.getList(String.class);

                if (list == null) return;

                var replaced = list.stream().map(this::replace).toList();

                if (!replaced.equals(list)) node.set(replaced);
            } else {
                var value = node.getString();

                if (value == null) return;

                var replaced = replace(value);

                if (!replaced.equals(value)) node.set(replaced);
            }
        } catch (SerializationException ignored) {
            // Skip values that can't be serialized or deserialized
        }
    }

    private String replace(String value) {
        return value
                .replace("LibreLogin", "AegisAuth")
                .replace("librelogin", "aegisauth")
                .replace("LIBRELOGIN", "AEGISAUTH")
                .replace("LibrePremium", "AegisAuth")
                .replace("librepremium", "aegisauth");
    }
}
