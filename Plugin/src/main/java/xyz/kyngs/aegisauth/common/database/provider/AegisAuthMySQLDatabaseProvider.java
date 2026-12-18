/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package xyz.kyngs.aegisauth.common.database.provider;

import xyz.kyngs.aegisauth.api.database.connector.MySQLDatabaseConnector;
import xyz.kyngs.aegisauth.common.AuthenticAegisAuth;
import xyz.kyngs.aegisauth.common.database.connector.AuthenticMySQLDatabaseConnector;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AegisAuthMySQLDatabaseProvider extends AegisAuthSQLDatabaseProvider {
    public AegisAuthMySQLDatabaseProvider(MySQLDatabaseConnector connector, AuthenticAegisAuth<?, ?> plugin) {
        super(connector, plugin);
    }

    public AegisAuthMySQLDatabaseProvider(MySQLDatabaseConnector connector, AuthenticAegisAuth<?, ?> plugin, String table) {
        super(connector, plugin, table);
    }

    @Override
    protected List<String> getColumnNames(Connection connection) throws SQLException {
        var resultSet = connection.prepareStatement("SELECT column_name FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_NAME='" + table + "' and TABLE_SCHEMA='" + ((AuthenticMySQLDatabaseConnector) connector).get(AuthenticMySQLDatabaseConnector.Configuration.NAME) + "'")
                .executeQuery();

        var columns = new ArrayList<String>();
        while (resultSet.next()) {
            columns.add(resultSet.getString("column_name"));
        }

        return columns;
    }

    @Override
    protected String getIgnoreSyntax() {
        return "IGNORE";
    }

    @Override
    protected String addUnique(String column) {
        return "CREATE UNIQUE INDEX %s_index ON %s(%s)".formatted(column, table, column);
    }
}
