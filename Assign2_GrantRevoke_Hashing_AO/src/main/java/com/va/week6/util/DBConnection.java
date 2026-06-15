package com.va.week6.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//============== My DataBase Connection Is Done Here .........

public class DBConnection {
	public static Connection getConnection()  {
		
		Connection con = null;
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/assign2db", "root", "Andy4life");
			
			
		} catch (SQLException | ClassNotFoundException e) {
			printSQLException((SQLException) e);
			
		}
		return con;
		
	}
	
	private static void printSQLException(SQLException ex) {
		for (Throwable e : ex) {
			if (e instanceof SQLException) {

				e.printStackTrace(System.err);
				System.err.println("SQLState: " + ((SQLException) e).getSQLState());
				System.err.println("Error Code: " + ((SQLException) e).getErrorCode());
				System.err.println("Message: " + e.getMessage());
				Throwable t = ex.getCause();
				while (t != null) {
					System.out.println("Cause: " + t);
					t = t.getCause();

				}
			}

		}

	}

}
