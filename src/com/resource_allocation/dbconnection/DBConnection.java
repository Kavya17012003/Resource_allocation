package com.resource_allocation.dbconnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	// open a connection

	public static Connection getConnection()

	{

		String connectionURL = "jdbc:mysql://localhost:3306/resource_allocation?useSSL=false";

		String userName = "root";

		String password = "root";

		Connection connection = null;

		try {

			connection = DriverManager.getConnection(connectionURL, userName, password);

		} catch (SQLException e) {

			e.printStackTrace();

		}

		return connection;

	}

	// close the connection

	public static void closeConnection(Connection connection)

	{

		try {

			connection.close();

		} catch (SQLException e) {

			e.printStackTrace();

		}

	}
}
