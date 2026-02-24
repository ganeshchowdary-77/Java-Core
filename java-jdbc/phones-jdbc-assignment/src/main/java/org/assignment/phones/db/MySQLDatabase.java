package org.assignment.phones.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySQLDatabase implements DatabaseManager{
    @Override
    public Connection connectDB() {
        String url = "jdbc:mysql://localhost:3306/phones_db";
        String username = "root";
        String password = "root";
        Connection con = null;
        try{
            con = DriverManager.getConnection(url,username, password);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return con;
    }
}
