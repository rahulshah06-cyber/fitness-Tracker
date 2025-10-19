package utilities;

import app.App;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import static java.lang.System.exit;

public class Database {

	private static Connection connection = null;

	public static void checkConnection() {
		try {
			if (connection == null) {
				connection = DriverManager.getConnection("jdbc:mysql://localhost/" + App.getDatabase(), "root", "");
			}
		} catch (Exception exception) {
			showError();
		}
	}

	public static ResultSet executeQuery(String query) {
		try {
			assert connection != null;
			PreparedStatement statement = connection.prepareStatement(query);
			return statement.executeQuery();
		} catch (Exception exception) {
			showError();
			return null;
		}
	}

	public static int executeUpdate(String update) {
		try {
			assert connection != null;
			PreparedStatement statement = connection.prepareStatement(update);
			return statement.executeUpdate();
		} catch (Exception exception) {
			showError();
			return 0;
		}
	}

	public static void showError() {
		System.err.println("Error connecting to MySQL database '" + App.getDatabase() + "'");
		System.err.println("Please ensure MySQL is running and the database exists.");
		exit(1);
	}

}