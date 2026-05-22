package com.example.inventory.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class Database {
    private Database() {
    }

    public static Connection getConnection() throws SQLException {
        String url = Env.getRequired("SUPABASE_DB_URL");
        Properties properties = new Properties();
        properties.setProperty("user", Env.getRequired("SUPABASE_DB_USER"));
        properties.setProperty("password", Env.getRequired("SUPABASE_DB_PASSWORD"));
        properties.setProperty("sslmode", "require");
        return DriverManager.getConnection(url, properties);
    }
}
