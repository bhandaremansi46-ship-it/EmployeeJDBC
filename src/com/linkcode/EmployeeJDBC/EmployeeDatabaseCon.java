package com.linkcode.EmployeeJDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class EmployeeDatabaseCon {
	private static final String driver="com.mysql.cj.jdbc.Driver";
	private static final String url="jdbc:mysql://localhost:3306/EmployeeJDBC";
	private static final String username="root";
    private static final String password="mansi@123";
	
	public static  Connection dbconnection() throws ClassNotFoundException, SQLException {
		Class.forName(driver);
		return DriverManager.getConnection(url, username, password);
	}
	

}
