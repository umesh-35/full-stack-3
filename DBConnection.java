package com.klu.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/Fullstack?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
        String user = "umesh3535";
        String password = "Dondapati@1";

        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url, user, password);
    }
}