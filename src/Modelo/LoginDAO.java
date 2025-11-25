/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import Util.ConexionBD;
import java.sql.Connection;



/**
 *
 * @author SISTEMAS 11
 */
public class LoginDAO {
  ConexionBD mysql = new ConexionBD();
    Connection con = mysql.conectar();
    
    public Usuarios login (String usuario, String password){
        Usuarios u = null;
        String sql = "SELECT * FROM usuarios WHERE usuario=? AND contraseña=?";
        
        try (PreparedStatement ps = con.prepareStatement(sql)){
            
            ps.setString(1, usuario);
            ps.setString(2, password);
            
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()){
                u = new Usuarios();
                u.setId(rs.getInt("id"));
                u.setUsuario(rs.getString("usuario"));
                u.setContraseña(rs.getString("contraseña"));
                u.setRol (rs.getString("rol"));
                
            }
        } catch (Exception e){
          e.printStackTrace();
        }
        return u;
    }
}
