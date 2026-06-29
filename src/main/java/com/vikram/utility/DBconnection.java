package com.vikram.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBconnection {
	Connection con = null;
	public Connection getConnection() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/job_tracker", "root", "root");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		return con;
	}

}