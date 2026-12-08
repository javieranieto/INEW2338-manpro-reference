package edu.tstc.autoshop.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * A quick check that JDBC works: connects to the database and prints
 * every customer. Run it with the "Run" button above main() in VS Code.
 *
 * (In M4L4 this job moves into a CustomerRepository.)
 */
public class ShowCustomers {

    public static void main(String[] args) {
        // The SQL we want to run. No values to fill in, so no "?" yet.
        String sql = "SELECT id, name, phone FROM customers";

        // Everything inside try (...) is closed automatically at the end:
        // first the rows, then the statement, then the connection.
        try (Connection conn = Database.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql);
             ResultSet rows = statement.executeQuery()) {

            // rows.next() moves to the next row, and returns false
            // when there are no more rows.
            while (rows.next()) {
                int id = rows.getInt("id");
                String name = rows.getString("name");
                String phone = rows.getString("phone");
                System.out.println(id + ": " + name + " (" + phone + ")");
            }
        } catch (SQLException e) {
            System.out.println("Could not load customers: " + e.getMessage());
        }
    }
}
