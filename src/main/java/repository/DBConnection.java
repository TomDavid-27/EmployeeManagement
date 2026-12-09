package repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

	public static Connection myConnection() {

		Connection con = null;

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			String url = "jdbc:mysql://localhost:3306/employee";
			String username = "root";
			String password = "1234";

			con = DriverManager.getConnection(url, username, password);

			System.out.println("Connection Successful.");

		} catch (ClassNotFoundException e) {

			System.out.println("MySQL Driver Not Found!");
			e.printStackTrace();

		} catch (SQLException e) {

			System.out.println("Database Connection Failed!");
			e.printStackTrace();

		}

		return con;
	}
}