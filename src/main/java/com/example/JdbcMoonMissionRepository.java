package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class JdbcMoonMissionRepository implements MoonMissionRepository {

    private final DataSource dataSource;

    /**
     * Creates a repository backed by the given DataSource.
     *
     * @param dataSource the DataSource used to obtain database connections for repository operations
     */
    public JdbcMoonMissionRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    /**
     * Retrieve all spacecraft names stored in the `moon_mission` table.
     *
     * @return a list of spacecraft names from the `moon_mission` table; the list is empty if no rows are found
     * @throws SQLException if a database access error occurs
     */
    @Override
    public List<String> findAllSpacecraftNames() throws SQLException {
        List<String> names = new ArrayList<>();
        String sql = "SELECT spacecraft FROM moon_mission";
        try (Connection connection = dataSource.getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                names.add(rs.getString("spacecraft"));
            }
        }
        return names;
    }


    /**
     * Fetches the database row for the mission with the specified mission ID.
     *
     * @param missionId the primary key of the mission to retrieve
     * @param connection JDBC connection used to create and execute the query; this method does not close it
     * @return a ResultSet positioned before the first row containing the matching mission (empty if no match)
     * @throws SQLException if a database access error occurs
     * 
     * Note: the returned ResultSet is produced by a PreparedStatement created inside this method; the caller is responsible for closing both the ResultSet and its originating PreparedStatement.
     */
    @Override
    public ResultSet findMissionById(long missionId, Connection connection) throws SQLException {
        String sql = "SELECT * FROM moon_mission WHERE mission_id = ?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setLong(1, missionId);
        return stmt.executeQuery();
    }

    /**
     * Count moon missions whose launch_date falls in the specified year.
     *
     * @param year the launch year to count missions for
     * @return the number of missions launched in the specified year
     * @throws SQLException if a database access error occurs
     */
    @Override
    public int countMissionsByYear(int year) throws SQLException {
        String sql = "SELECT COUNT(*) FROM moon_mission WHERE YEAR(launch_date) = ?";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, year);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
                return 0;
            }
        }
    }
}