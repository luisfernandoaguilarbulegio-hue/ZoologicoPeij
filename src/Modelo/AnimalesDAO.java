/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

import Util.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AnimalesDAO {
    ConexionBD conectar = new ConexionBD();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    //METODO PARA EL BOTON LISTAR
    public List<Animales> listar() {
        List<Animales>datos = new ArrayList<>();
        String sql = "select * from animales";
        try{
            con = conectar.conectar();
            ps = con.prepareStatement(sql);
            rs=ps.executeQuery();
            
            while (rs.next()){
                Animales u = new Animales ();
                u.setIDANIMALES(rs.getInt(1));
                u.setNOMBRE(rs.getString(2));
                u.setESPECIE(rs.getString(3));
                u.setSEXO(rs.getString(4));
                u.setNOMBRECIENTIFICO(rs.getString(5));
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
    public int agregarDAO (Animales u){
        String sql = "insert into animales (NOMBRE, ESPECIE, SEXO, NOMBRECIENTIFICO) values (?,?,?,?) ";
        try{
            
            con = conectar.conectar();
            ps = con.prepareStatement(sql);
            
            ps.setString(1, u.getNOMBRE());
            ps.setString(2, u.getESPECIE());
            ps.setString(3, u.getSEXO());
            ps.setString(4, u.getNOMBRECIENTIFICO());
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
    public int Actualizar (Animales u) {
        String sql = "update animales set NOMBRE=?, ESPECIE=?, SEXO=?, NOMBRECIENTIFICO=? Where IDANIMALES=?";
        try {
            con=conectar.conectar();
            ps=con.prepareStatement(sql);
            
            ps.setString(1,u.getNOMBRE());
            ps.setString(2,u.getESPECIE());
            ps.setString(3,u.getSEXO());
            ps.setString(4,u.getNOMBRECIENTIFICO());
            ps.setInt(5,u.getIDANIMALES());
            
            ps.executeUpdate();
        } catch (Exception e){
        }
        return 1;
    }
    //METODO PARA ELIMINAR
    public void Eliminar (int IDANIMALES){
        String sql = "delete from animales where IDANIMALES="+IDANIMALES;
        try {
            con=conectar.conectar();
            ps=con.prepareStatement(sql);
            ps.executeUpdate();
        } catch(Exception e){       
        } 
    }
   
}
