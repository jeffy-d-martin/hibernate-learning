
package com.jeffy.jdbc.withoutpooling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JdbcWithoutPooling {

    private static final String URL =
            "jdbc:mysql://localhost:3306/jdbcdemo";

    private static final String USERNAME = "root";

    private static final String PASSWORD = "jeffy";

    public static void main(String[] args) {

        for (int i = 1; i <= 3; i++) {

            System.out.println("\nRequest: " + i);

            try (
                    Connection connection = DriverManager.getConnection(
                            URL, USERNAME, PASSWORD
                    );

                    PreparedStatement ps = connection.prepareStatement(
                            "SELECT * FROM user"
                    );

                    ResultSet rs = ps.executeQuery()
            ) {

                System.out.println("New database connection created!");

                while (rs.next()) {

                    System.out.println(
                            "User ID: " + rs.getInt("id")
                    );

                    System.out.println(
                            "Email: " + rs.getString("email")
                    );
                }

            } catch (SQLException e) {

                System.out.println("Database error: " + e.getMessage());

            }

            System.out.println("Connection closed!");
        }
    }
}
