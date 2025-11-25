/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import Util.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CuidadoresDAO {
    ConexionBD conectar = new ConexionBD();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    //METODO PARA EL BOTON LISTAR
    public List<Cuidadores> listar() {
        List<Cuidadores>datos = new ArrayList<>();
        String sql = "select * from cuidadores";
        try{
            con = conectar.conectar();
            ps = con.prepareStatement(sql);
            rs=ps.executeQuery();
            
            while (rs.next()){
                Cuidadores u = new Cuidadores ();
                u.setIdCuidadores(rs.getInt(1));
                u.setNombre(rs.getString(2));
                u.setEspecialidad(rs.getString(3));
                u.setTurno(rs.getString(4));
                u.setTelefono(rs.getString(5));
                datos.add(u);           
            }
        } catch (Exception e){
            e.printStackTrace(); 
        }finally {
        try { if (rs != null) rs.close(); } catch (Exception e) {}
        try { if (ps != null) ps.close(); } catch (Exception e) {}
        try { if (con != null) con.close(); } catch (Exception e) {}
        }
        return datos;
    }
    
    //METODO PARA EL BOTON AGREGAR
    public int agregarDAO (Cuidadores u){
        String sql = "insert into cuidadores (Nombre, Especialidad, Turno, Telefono) values (?,?,?,?) ";
        try{
            
            con = conectar.conectar();
            ps = con.prepareStatement(sql);
            
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getEspecialidad());
            ps.setString(3, u.getTurno());
            ps.setString(4, u.getTelefono());
            ps.executeUpdate();
        }catch (Exception e){
            e.printStackTrace(); 
        }finally {
        try { if (ps != null) ps.close(); } catch (Exception e) {}
        try { if (con != null) con.close(); } catch (Exception e) {}
        }
        return 1;
    }
    //METODOS PARA EL BOTON ACTUALIZAR
    public int Actualizar (Cuidadores u) {
        String sql = "update cuidadores set Nombre=?, Especialidad=?, Turno=?, Telefono=? Where IdCuidadores=?";
        try {
            con=conectar.conectar();
            ps=con.prepareStatement(sql);
            ps.setString(1,u.getNombre());
            ps.setString(2,u.getEspecialidad());
            ps.setString(3,u.getTurno());
            ps.setString(4,u.getTelefono());
            ps.setInt(5,u.getIdCuidadores());
           
            
            ps.executeUpdate();
        } catch (Exception e){
        }
        return 1;
    }
     //METODO PARA ELIMINAR
    public void Eliminar (int IdCuidadores){
        String sql = "delete from Cuidadores where IdCuidadores="+IdCuidadores;
        try {
            con=conectar.conectar();
            ps=con.prepareStatement(sql);
            ps.executeUpdate();
        } catch(Exception e){
                
        } 
        
    }
}
