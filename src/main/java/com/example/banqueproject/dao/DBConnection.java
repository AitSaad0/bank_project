package com.example.banqueproject.dao;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public class DBConnection {

    private static HikariDataSource dataSource;

    public static void init() {
        HikariConfig config = new HikariConfig();

        String host     = System.getenv("DB_HOST");
        String port     = System.getenv("DB_PORT");
        String dbName   = System.getenv("DB_NAME");
        String user     = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        System.out.println("host : " + host);
        System.out.println("port : " + port);
        System.out.println("dbName : " + dbName);
        System.out.println("user : " + user);
        System.out.println("password : " + password);
        String url = "jdbc:mysql://" + host + ":" + port + "/" + dbName
                + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

        config.setDriverClassName("com.mysql.cj.jdbc.Driver"); // ← add this
        config.setJdbcUrl(url);
        config.setUsername(user);
        config.setPassword(password);

        config.setMaximumPoolSize(5);
        config.setMinimumIdle(2);
        config.setIdleTimeout(30000);
        config.setConnectionTimeout(20000);
        config.setMaxLifetime(1800000);

        dataSource = new HikariDataSource(config);
        System.out.println("Connection pool initialized — " + url);
    }

    public static Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    public static void close() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
            System.out.println("✅ Connection pool closed");
        }
    }
}