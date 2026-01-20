package com.klu.jdbc;

import java.sql.Connection;
import java.sql.Statement;
public class CreateTable {
    public static void main(String[] args) {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            String sql = "CREATE TABLE IF NOT EXISTS employee (" +
                         "empid INT PRIMARY KEY, " +
                         "empname VARCHAR(40))";
            st.executeUpdate(sql);
            System.out.println("Table created successfully");
            st.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}