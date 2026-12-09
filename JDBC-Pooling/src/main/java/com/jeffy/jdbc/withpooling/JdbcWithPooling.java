
package com.jeffy.jdbc.withpooling;

import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JdbcWithPooling {

    public static void main(String[] args) {

        HikariDataSource dataSource =
                DatabaseConfig.getDataSource();

        try {

            for (int i = 1; i <= 3; i++) {

                System.out.println("\nRequest: " + i);

                try (
                        Connection connection =
                                dataSource.getConnection();

                        PreparedStatement ps =
                                connection.prepareStatement(
                                        "SELECT * FROM user"
                                );

                        ResultSet rs = ps.executeQuery()
                ) {

                    System.out.println(
                            "Connection borrowed from HikariCP!"
                    );

                    while (rs.next()) {

                        System.out.println(
                                "User ID: " + rs.getInt("id")
                        );

                        System.out.println(
                                "Email: " + rs.getString("email")
                        );
                    }

                } catch (SQLException e) {
                    System.out.println(
                            "Database error: " + e.getMessage()
                    );
                }

                System.out.println(
                        "Connection returned to HikariCP!"
                );
            }

        } finally {

            dataSource.close();

            System.out.println("\nConnection Pool Closed!");
        }
    }
}
