/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package xyz.kyngs.aegisauth.common.database.provider;

import xyz.kyngs.aegisauth.api.database.connector.PostgreSQLDatabaseConnector;
import xyz.kyngs.aegisauth.common.AuthenticAegisAuth;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AegisAuthPostgreSQLDatabaseProvider extends AegisAuthSQLDatabaseProvider {
    public AegisAuthPostgreSQLDatabaseProvider(PostgreSQLDatabaseConnector connector, AuthenticAegisAuth<?, ?> plugin) {
        super(connector, plugin);
    }

    public AegisAuthPostgreSQLDatabaseProvider(PostgreSQLDatabaseConnector connector, AuthenticAegisAuth<?, ?> plugin, String table) {
        super(connector, plugin, table);
    }

    @Override
    protected List<String> getColumnNames(Connection connection) throws SQLException {
        var resultSet = connection.prepareStatement("SELECT column_name FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_NAME='" + table + "' and TABLE_SCHEMA='public'")
                .executeQuery();

        var columns = new ArrayList<String>();
        while (resultSet.next()) {
            columns.add(resultSet.getString("column_name"));
        }

        return columns;
    }

    @Override
    protected String getIgnoreSuffix() {
        return " ON CONFLICT DO NOTHING";
    }

    @Override
    protected String addUnique(String column) {
        return "CREATE UNIQUE INDEX %s_index ON %s(%s)".formatted(column, table, column);
    }
}
