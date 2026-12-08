package edu.tstc.autoshop.repository;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Opens connections to the MySQL database.
 *
 * The connection details (url, user, password) are NOT written here.
 * They live in the file "db.properties", in the project folder, which
 * is listed in .gitignore. That way the password stays on your computer
 * and never goes to GitHub.
 */
public class Database {

    // The settings file, in the project folder (next to pom.xml).
    private static final String SETTINGS_FILE = "db.properties";

    // Opens a new connection to the database and returns it.
    // Whoever calls this must close it: use it inside try (...) so
    // Java closes it automatically.
    public static Connection getConnection() throws SQLException {
        // A Properties object holds "key=value" pairs read from a file.
        Properties settings = new Properties();

        // Read db.properties. try (...) closes the file when we're done.
        try (FileInputStream file = new FileInputStream(SETTINGS_FILE)) {
            settings.load(file);
        } catch (IOException e) {
            // We turn the file error into a SQLException, so the code that
            // calls getConnection() only has to catch one kind of error.
            throw new SQLException("Could not read " + SETTINGS_FILE
                    + ". Copy db.properties.example to db.properties and fill it in.", e);
        }

        String url = settings.getProperty("db.url");
        String user = settings.getProperty("db.user");
        String password = settings.getProperty("db.password");

        // DriverManager finds the MySQL driver (from pom.xml) and connects.
        return DriverManager.getConnection(url, user, password);
    }
}
