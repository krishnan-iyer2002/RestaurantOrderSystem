package com.anudip.utility;

/*ctrl+spac + enter */
import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {
	
	private static Connection con = null;
	
	public static Connection establishConnetion() {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/dashboard", "root", "Krishnan@2002");
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return con;
	}
	
	public static void main(String[] args) {
		Connection con = DbConnection.establishConnetion();
		if(con != null)
			System.out.println("Connected...");
		else
			System.out.println("Not Connected...");
	}

}

