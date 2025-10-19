package app;

import utilities.Database;

public class App {

	private static String title, database, file;

	static {
		title = "Fitbliss";
		database = "fitbliss";
		file = "Fitbliss-History.txt";
	}

	public static void main(String[] args) {
		System.out.println("Fitbliss Backend Service");
		System.out.println("Database: " + database);
		System.out.println("History file: " + file);
		
		// Initialize database connection
		Database.checkConnection();
		
		System.out.println("Backend service initialized successfully!");
	}

	public static String getTitle() {
		return title;
	}

	public static String getDatabase() {
		return database;
	}

	public static String getFile() {
		return file;
	}

}
