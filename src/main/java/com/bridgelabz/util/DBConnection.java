package com.bridgelabz.util;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@Component
public class DBConnection {
    private static final String URL="jdbc:postgresql://localhost:5432/addressbook";;
    private static final String USER="postgres";
    private static final String PASSWORD="navya1017";
    public static final Connection getConnection() throws ClassNotFoundException, SQLException {
        Class.forName("org.postgresql.Driver");

        return DriverManager.getConnection(
                URL,
                USER,
                PASSWORD
        );

    }
}
