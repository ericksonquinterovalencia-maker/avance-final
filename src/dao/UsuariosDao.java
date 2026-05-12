/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import modelo.Usuarios;

public class UsuariosDao {

    // Ya no instanciamos la conexión aquí arriba para evitar errores de objeto nulo
    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    
    public boolean registrarUsuario(Usuarios usr) {
        String sql = "INSERT INTO usuarios (nombre, usuario, password, rol) VALUES (?, ?, ?, ?)";

        try {
            // LLAMADA CORRECTA: Usamos el nombre de tu clase y tu método 'conectar()'
            con = Conexion.conectar(); 
            
            if (con != null) {
                ps = con.prepareStatement(sql);
                ps.setString(1, usr.getNombre());
                ps.setString(2, usr.getUsuario());
                ps.setString(3, usr.getPassword());
                ps.setString(4, usr.getRol());
                ps.execute();
                return true;
            } else {
                System.out.println("La conexión regresó NULL");
                return false;
            }
        } catch (SQLException e) {
            System.out.println("Error al registrar: " + e.toString());
            return false;
        } finally {
            try {
                if (con != null) con.close();
            } catch (SQLException e) {
                System.out.println("Error al cerrar: " + e.toString());
            }
        }
    }
   
    public List<Usuarios> ListarUsuarios() {
    List<Usuarios> Lista = new ArrayList<>();
    String sql = "SELECT * FROM usuarios";
    try {
        con = Conexion.conectar();
        ps = con.prepareStatement(sql);
        rs = ps.executeQuery();
        while (rs.next()) {
            Usuarios usr = new Usuarios();
            usr.setId(rs.getInt("id"));
            usr.setNombre(rs.getString("nombre"));
            usr.setUsuario(rs.getString("usuario"));
            usr.setRol(rs.getString("rol"));
            Lista.add(usr);
        }
    } catch (SQLException e) {
        System.out.println("Error al listar: " + e.toString());
    }
    return Lista;
    
}
    // MÉTODO PARA MODIFICAR
public boolean modificarUsuario(Usuarios usr) {
    String sql = "UPDATE usuarios SET nombre=?, usuario=?, password=?, rol=? WHERE id=?";
    try {
        con = Conexion.conectar();
        ps = con.prepareStatement(sql);
        ps.setString(1, usr.getNombre());
        ps.setString(2, usr.getUsuario());
        ps.setString(3, usr.getPassword());
        ps.setString(4, usr.getRol());
        ps.setInt(5, usr.getId());
        ps.execute();
        return true;
    } catch (SQLException e) {
        System.out.println(e.toString());
        return false;
    }
}

// MÉTODO PARA ELIMINAR
public boolean eliminarUsuario(int id) {
    String sql = "DELETE FROM usuarios WHERE id = ?";
    try {
        con = Conexion.conectar();
        ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.execute();
        return true;
    } catch (SQLException e) {
        System.out.println(e.toString());
        return false;
    }
}
public Usuarios loguear(String usuario, String password) {
    Usuarios usr = new Usuarios();
    // Traemos todo (*) para que no falte nada
    String sql = "SELECT * FROM usuarios WHERE usuario = ? AND password = ?";
    try {
        con = Conexion.conectar();
        ps = con.prepareStatement(sql);
        ps.setString(1, usuario);
        ps.setString(2, password);
        rs = ps.executeQuery();
        if (rs.next()) {
            usr.setId(rs.getInt("id"));
            usr.setNombre(rs.getString("nombre"));
            usr.setUsuario(rs.getString("usuario"));
            usr.setPassword(rs.getString("password")); // <--- IMPORTANTE: Setea el pass
            usr.setRol(rs.getString("rol"));
        }
    } catch (SQLException e) {
        System.out.println(e.toString());
    }
    return usr;
}
}

