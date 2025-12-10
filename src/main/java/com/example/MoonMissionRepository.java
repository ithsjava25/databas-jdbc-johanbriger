package com.example;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public interface MoonMissionRepository {
    /**
 * Retrieve the names of all spacecraft recorded in the repository.
 *
 * @return a list of spacecraft names; empty if no spacecraft are recorded.
 * @throws SQLException if a database access error occurs.
 */
List<String> findAllSpacecraftNames() throws SQLException;
    /**
 * Retrieve the database result set containing the mission record for the specified mission ID.
 *
 * @param missionId the identifier of the mission to look up
 * @return a ResultSet containing the mission row(s) for the given ID; may be empty if no match
 * @throws SQLException if a database access error occurs while executing the query
 */
ResultSet findMissionById(long missionId, Connection connection) throws SQLException;
    /**
 * Counts moon missions that occurred in the specified calendar year.
 *
 * @param year the calendar year (e.g., 1969) for which to count missions
 * @return the number of missions that took place in the given year
 * @throws SQLException if a database access error occurs
 */
int countMissionsByYear(int year) throws SQLException;
}