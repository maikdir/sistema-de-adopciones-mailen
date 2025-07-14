package org.example.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private static final String URL = "jdbc:h2:./veterinariaDB";
    private static final String USER = "mai";
    private static final String PASSWORD = "123";

    private static Connection connection;

    private Database(Connection connection) {
        this.connection = connection;
    }

    public static Connection getConnection() {
        if (connection == null) {
            try{
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Database connection established");
            }catch(SQLException e){
                throw new RuntimeException("Error al conectarse a la base de datos", e);
            }
        } return connection;
    }
}
