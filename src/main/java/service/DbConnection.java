package service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
	String url="jdbc:mysql://localhost:3306/University";
	String username="root";
	String password="Sla@9843";
	
	
	public Connection dbConnection() {
		Connection conn = null;
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
			conn=DriverManager.getConnection(url,username,password);
		}catch(SQLException e) {
			System.out.println(e.getMessage());
		}catch(ClassNotFoundException e) {
			System.out.println(e.getMessage());
		}
			return conn;
	}
	
}
