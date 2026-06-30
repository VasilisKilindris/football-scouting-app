package com.football;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//Κλάσση συνδεσημότητας με τον server της PostGre
public class DatabaseManager {
    private static final String URL = "jdbc:postgresql://10.96.12.40:5432/d_vkylindris?currentSchema=scoutingdb";
    private static final String USER = "d_vkylindris";
    private static final String PASSWORD = "vkylindris";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}



