package com.example;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;

public class SimpleDriverManagerDataSource implements DataSource {
    private final String url;
    private final String user;
    private final String password;

    /**
     * Creates a new SimpleDriverManagerDataSource with the given JDBC URL and credentials.
     *
     * @param url the JDBC connection URL
     * @param user the database username
     * @param password the database password
     */
    public SimpleDriverManagerDataSource(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    /**
     * Obtain a new JDBC Connection configured with the instance's URL, user, and password.
     *
     * @return a new {@link java.sql.Connection} to the configured database
     * @throws SQLException if a database access error occurs or the connection cannot be established
     */
    @Override
    public Connection getConnection() throws SQLException {
        // Skapar en ny Connection varje gång den anropas.

        return DriverManager.getConnection(url, user, password);
    }
}