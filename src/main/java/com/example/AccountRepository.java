package com.example;

import java.sql.SQLException;

public interface AccountRepository {
    boolean findByNameAndPassword(String username, String password) throws SQLException;
    int create(String firstName, String lastName, String ssn, String password, String username) throws SQLException;
    int updatePassword(long userId, String newPassword) throws SQLException;
    int delete(long userId) throws SQLException;
}
