/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    // Añadimos 'static' para poder llamarlo desde cualquier lado sin complicaciones
    public static Connection conectar() {
        try {
            String myURL = "jdbc:mysql://localhost:3306/VECA";
            Connection con = DriverManager.getConnection(myURL, "root", "123456789");
            return con;
        } catch (SQLException e) {
            System.out.println("Error en la conexión: " + e.toString());
            return null;
        }
    }
}