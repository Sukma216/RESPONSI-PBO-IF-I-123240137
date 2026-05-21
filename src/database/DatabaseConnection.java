/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DatabaseConnection {
    private static final String jdbc_driver = "com.mysql.cj.jdbc.Driver";
    private static final String nama_db = "karyawan";
    private static final String url_db = "jdbc:mysql://localhost:3306/" + nama_db;
    private static final String user_db = "root";
    private static final String password_db = "";
    
    private static Connection connection = null;
    
    private DatabaseConnection(){}
    public static Connection getConnection() throws SQLException{
        if (connection == null || connection.isClosed())  {
            try{
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection =DriverManager.getConnection(url_db, user_db, password_db);
                System.out.println("Koneksi ke database berhasil");
            } catch(ClassNotFoundException  e){
                throw new SQLException("MySQL JDBC Driver tidak ditemukan: " + e.getMessage());
            }
        }
            return connection;
    }
            
}
