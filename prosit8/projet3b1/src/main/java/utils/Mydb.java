package utils;

import java.sql.Connection;

import java.sql.*;

public class Mydb {
    Connection conn;
    String url= "jdbc:mysql://localhost:3306/testt";
    String user="root";
    String password="";
    Statement ste;
    private static Mydb Instance;
    public static Mydb getInastance(){
        if(Instance==null) {
            Instance = new Mydb();
        }
        return Instance;

    }

    private Mydb () {
        try {
            this.conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connection established");
        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
        }

    }
    public Connection getConn(){
        return conn;
    }

}
