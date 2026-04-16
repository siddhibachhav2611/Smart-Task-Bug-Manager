package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	
	    public static Connection getConnection() {
	        Connection conn = null;

	        try {
	            // Load Oracle Driver
	            Class.forName("oracle.jdbc.driver.OracleDriver");

	            // Oracle connection URL
	            String url = "jdbc:oracle:thin:@localhost:1521:xe";
	            String user = "system";   // your username
	            String pass = "password"; // your password

	            conn = DriverManager.getConnection(url, user, pass);

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return conn;
	    }
	}

