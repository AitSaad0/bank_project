package com.example.banqueproject.listener;

import com.example.banqueproject.dao.DBConnection;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;

public class AppListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try {
            DBConnection.init();
            System.out.println("Application started — DB pool ready");
        } catch (Exception e) {
            System.err.println("STARTUP FAILED: " + e.getMessage());
            e.printStackTrace(); // this will show the real cause in Tomcat logs
            throw new RuntimeException("Failed to initialize DB connection pool", e);
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        try {
            DBConnection.close();
            System.out.println("Application stopped");
        } catch (Exception e) {
            System.err.println("Error during shutdown: " + e.getMessage());
        }
    }
}