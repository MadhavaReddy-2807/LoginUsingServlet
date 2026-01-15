package com.madhava;

import com.mysql.cj.protocol.Resultset;

import java.sql.*;

public class Logindb {
    String url = "jdbc:mysql://localhost:3306/mydb";
    String username = "root";
    String password = "1234567890";

    String Create_query =
            "CREATE TABLE IF NOT EXISTS login (" +
                    "id INT PRIMARY KEY AUTO_INCREMENT, " +
                    "uname VARCHAR(50) NOT NULL, " +
                    "password VARCHAR(100) NOT NULL" +
                    ")";
    String insert_query="INSERT INTO LOGIN (uname,password) VALUES (?,?)";
    Connection connection;
    String check_query="Select * from login where uname=? and password=?";
    public Logindb() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        this.connection = DriverManager.getConnection(url, username, password);
        PreparedStatement create=connection.prepareStatement(Create_query);
          create.execute();
    }
    public boolean check(String username,String password) throws SQLException {
        PreparedStatement check=connection.prepareStatement(check_query);
        check.setString(1,username);
        check.setString(2,password);
        ResultSet rs=check.executeQuery();
        if(rs.next())
        {
            return true;
        }
        else return false;
    }
    public void insert(String username,String password) throws SQLException {
        PreparedStatement insert=connection.prepareStatement(insert_query);
        insert.setString(1,username);
        insert.setString(2,password);
        insert.executeUpdate();
    }

}
