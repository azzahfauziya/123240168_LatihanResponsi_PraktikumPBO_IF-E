/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pbo.latres.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author ACER
 */
public class DbConnection {
    private static volatile DbConnection instance;
    private Connection connection;
    
    private DbConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/latihanresponsi";
            String user = "root";
            String password = "";
            this.connection = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            throw new RuntimeException("Koneksi gagal: " + e.getMessage());
        }
    }
    
    public static DbConnection getInstance() {
        if (instance == null) { 
            synchronized (DbConnection.class) {
                if (instance == null) { 
                    instance = new DbConnection();
                }
            }
        }
        return instance;
    }
    
    public Connection getConnection() {
        return connection;
    }
}
