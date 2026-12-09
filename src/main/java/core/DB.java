package core;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/** Derby connection and lightweight schema bootstrap for the shirt store. */
public final class DB {
    private static final String URL = System.getProperty(
            "shirtstore.db", "jdbc:derby:./data/shirtstoredb;create=true");

    private DB() {
        try {
            Path dataDirectory = Path.of("./data");
            Files.createDirectories(dataDirectory);
            Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
            try (Connection connection = DriverManager.getConnection(URL)) {
                createTableIfMissing(connection, "PRODUCT",
                    "CREATE TABLE product (" +
                    "product_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY, " +
                    "product_name VARCHAR(100) NOT NULL, " +
                    "product_description VARCHAR(500), " +
                    "product_color VARCHAR(50), " +
                    "product_size DECIMAL(5,2) NOT NULL, " +
                    "product_price DECIMAL(10,2) NOT NULL)");
                // Keep the customer table used by the original Week 14 site available.
                createTableIfMissing(connection, "SS_CUSTOMER",
                    "CREATE TABLE SS_Customer (Customer_ID INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY, " +
                    "Customer_First_Name VARCHAR(20) NOT NULL, Customer_Last_Name VARCHAR(20) NOT NULL)");
            }
        } catch (Exception e) {
            throw new ExceptionInInitializerError("Could not initialize Derby database: " + e.getMessage());
        }
    }

    private static void createTableIfMissing(Connection c, String table, String sql) throws SQLException {
        DatabaseMetaData metadata = c.getMetaData();
        try (ResultSet tables = metadata.getTables(null, "APP", table, new String[]{"TABLE"})) {
            if (!tables.next()) {
                try (Statement statement = c.createStatement()) { statement.executeUpdate(sql); }
            }
        }
    }

    private static class Holder { private static final DB INSTANCE = new DB(); }
    public static DB getInstance() { return Holder.INSTANCE; }
    public Connection connect() throws SQLException { return DriverManager.getConnection(URL); }
    public String getUrl() { return URL; }
}
