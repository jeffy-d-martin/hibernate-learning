
package com.jeffy.jdbc.withpooling;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class DatabaseConfig {

    private static final HikariDataSource dataSource;

    static {

        HikariConfig config = new HikariConfig();

        config.setJdbcUrl(
                "jdbc:mysql://localhost:3306/jdbcdemo"
        );

        config.setUsername("root");
        config.setPassword("jeffy");


        config.setMaximumPoolSize(5);
        config.setMinimumIdle(2);

        dataSource = new HikariDataSource(config);

        System.out.println("HikariCP Connection Pool Created!");
    }

    public static HikariDataSource getDataSource() {
        return dataSource;
    }
}
