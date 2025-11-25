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

public class VisitantesDAO {
    ConexionBD conectar = new ConexionBD();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    //METODO PARA EL BOTON LISTAR
    public List<Visitantes> listar() {
        List<Visitantes>datos = new ArrayList<>();
        String sql = "select * from visitantes";
        try{
            con = conectar.conectar();
            ps = con.prepareStatement(sql);
            rs=ps.executeQuery();
            
            while (rs.next()){
                Visitantes u = new Visitantes ();
                u.setIdVisitantes(rs.getInt(1));
                u.setNombre(rs.getString(2));
                u.setApellido(rs.getString(3));
                u.setEdad(rs.getString(4));
                u.setTipoEntrada(rs.getString(5));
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
    public int agregarDAO (Visitantes u){
        String sql = "insert into visitantes (Nombre, Apellido, Edad, TipoEntrada) values (?,?,?,?) ";
        try{
            
            con = conectar.conectar();
            ps = con.prepareStatement(sql);
            
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getApellido());
            ps.setString(3, u.getEdad());
            ps.setString(4, u.getTipoEntrada());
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
    public int Actualizar (Visitantes u) {
        String sql = "update visitantes set Nombre=?, Apellido=?, Edad=?, TipoVisitantes=? Where IdVisitantes=?";
        try {
            con=conectar.conectar();
            ps=con.prepareStatement(sql);
            ps.setString(1,u.getNombre());
            ps.setString(2,u.getApellido());
            ps.setString(3,u.getEdad());
            ps.setString(4,u.getTipoEntrada());
            ps.setInt(5,u.getIdVisitantes());
           
            
            ps.executeUpdate();
        } catch (Exception e){
        }
        return 1;
    }
     //METODO PARA ELIMINAR
    public void Eliminar (int IdVisitantes){
        String sql = "delete from visitantes where IdVisitantes="+IdVisitantes;
        try {
            con=conectar.conectar();
            ps=con.prepareStatement(sql);
            ps.executeUpdate();
        } catch(Exception e){
                
        } 
        
    }
}