/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package xyz.kyngs.aegisauth.common.database.provider;

import xyz.kyngs.aegisauth.api.database.connector.SQLiteDatabaseConnector;
import xyz.kyngs.aegisauth.common.AuthenticAegisAuth;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AegisAuthSQLiteDatabaseProvider extends AegisAuthSQLDatabaseProvider {
    public AegisAuthSQLiteDatabaseProvider(SQLiteDatabaseConnector connector, AuthenticAegisAuth<?, ?> plugin) {
        super(connector, plugin);
    }

    public AegisAuthSQLiteDatabaseProvider(SQLiteDatabaseConnector connector, AuthenticAegisAuth<?, ?> plugin, String table) {
        super(connector, plugin, table);
    }

    @Override
    protected List<String> getColumnNames(Connection connection) throws SQLException {
        var columns = new ArrayList<String>();

        var rs = connection.prepareStatement("PRAGMA table_info(" + table + ")").executeQuery();

        while (rs.next()) {
            columns.add(rs.getString("name"));
        }

        return columns;
    }

    @Override
    protected String getIgnoreSyntax() {
        return "OR IGNORE";
    }

    @Override
    protected String addUnique(String column) {
        return "CREATE UNIQUE INDEX %s_index ON %s(%s);".formatted(column, table, column);
    }
}
