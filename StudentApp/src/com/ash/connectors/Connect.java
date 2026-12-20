package com.ash.connectors;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

// db connection code
public class Connect {

	    public  static Connection getConnect() {
	    	 String url = "jdbc:mysql://localhost:3306/student";
	 	    String username = "YOUR_USERNAME";
	 	    String password = "YOUR_PASSWORD";

	 	    Connection conn = null;
	 	    PreparedStatement ps = null;

	        try {

	            Class.forName("com.mysql.cj.jdbc.Driver");

	            conn = DriverManager.getConnection(url, username, password);

	        } catch (ClassNotFoundException | SQLException e) {

	            e.printStackTrace();
	        }
	        return conn;
}
}
