/*
 * Establishing database connection
 * Author: HaileyShukla
 * COMP228 Lab6 Fall 2025
 */
package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {

    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String DB_URL = "jdbc:mysql://localhost:3306/week9_labwork";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "sqlcen";

    public static Connection getDBConnection() {
        try {
            Class.forName(DB_DRIVER);
            return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }
}
