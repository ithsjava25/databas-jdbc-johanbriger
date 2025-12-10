package com.example;

import java.sql.Connection;
import java.sql.SQLException;

public interface DataSource {
    /**
 * Obtain a database connection.
 *
 * @return a {@link java.sql.Connection} instance
 * @throws SQLException if a database access error occurs
 */
Connection getConnection() throws SQLException;
}