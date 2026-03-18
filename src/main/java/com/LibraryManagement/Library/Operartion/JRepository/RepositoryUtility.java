package com.LibraryManagement.Library.Operartion.JRepository;

import java.sql.Connection;
import java.sql.DriverManager;

public class RepositoryUtility {
	public static Connection getConnection() throws Exception {
		System.out.println("getconnection");
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Library_Management","root","2120");
		return con;
	}
}
