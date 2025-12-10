package com.example;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public interface MoonMissionRepository {
    List<String> findAllSpacecraftNames() throws SQLException;
    ResultSet findMissionById(long missionId, Connection connection) throws SQLException;
    int countMissionsByYear(int year) throws SQLException;
}
