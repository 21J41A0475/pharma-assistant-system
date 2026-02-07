package com.casestudy.pharma.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBUtil {
    public static Connection getConnection() throws ClassNotFoundException, SQLException {
        String url="jdbc:mysql://localhost:3306/pharma";
        String username="root";
        String password="4202";
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url,username,password);
    }
    private DBUtil(){

    }
}
