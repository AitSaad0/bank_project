package com.example.banqueproject.dao;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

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

        config.setDriverClassName("com.mysql.cj.jdbc.Driver");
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

        // ← Exécuter le script SQL automatiquement
        initDatabase();
    }

    // ← Nouvelle méthode
    private static void initDatabase() {
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement()) {

            InputStream is = DBConnection.class
                    .getResourceAsStream("/init.sql");

            if (is == null) {
                System.out.println("⚠️ init.sql not found!");
                return;
            }

            String sql = new String(is.readAllBytes(), StandardCharsets.UTF_8);

            // Exécuter chaque statement séparément
            for (String statement : sql.split(";")) {
                String trimmed = statement.trim();
                if (!trimmed.isEmpty()) {
                    stmt.execute(trimmed);
                }
            }

            System.out.println("✅ Tables created successfully!");

        } catch (Exception e) {
            System.out.println("❌ Error creating tables: " + e.getMessage());
        }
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