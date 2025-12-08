package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JdbcAccountRepository implements AccountRepository {

    private final DataSource dataSource;

    public JdbcAccountRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public boolean findByNameAndPassword(String username, String password) throws SQLException {
        String sql = "SELECT user_id FROM account WHERE name = ? AND password = ?";
        // Använder try-with-resources för att säkerställa att Connection stängs
        try (Connection connection = dataSource.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    @Override
    public int create(String firstName, String lastName, String ssn, String password, String username) throws SQLException {
        String sql = "INSERT INTO account (first_name, last_name, ssn, password, name) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, firstName);
            stmt.setString(2, lastName);
            stmt.setString(3, ssn);
            stmt.setString(4, password);
            stmt.setString(5, username);

            return stmt.executeUpdate();
        }
    }

    @Override
    public int updatePassword(long userId, String newPassword) throws SQLException {
        String sql = "UPDATE account SET password = ? WHERE user_id = ?";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, newPassword);
            stmt.setLong(2, userId);

            return stmt.executeUpdate();
        }
    }

    @Override
    public int delete(long userId) throws SQLException {
        String sql = "DELETE FROM account WHERE user_id = ?";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, userId);

            return stmt.executeUpdate();
        }
    }
}
