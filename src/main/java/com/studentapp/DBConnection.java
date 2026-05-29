package com.studentapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public static Connection connect() {
        String url = "jdbc:postgresql://localhost:5432/studentdb";
        String user = "postgres";
        // Change this to your PostgreSQL password
        String password = "ilovecinnamoroll";

        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}