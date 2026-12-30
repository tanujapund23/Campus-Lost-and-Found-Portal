package com.campus.servlet;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        String url = "jdbc:mysql://localhost:3306/campus_lost_found";
        String user = "root";
        String password = "YOUR_MYSQL_PASSWORD";

        return DriverManager.getConnection(url, user, password);
    }
}