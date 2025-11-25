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

public class EmpresaDAO {
    ConexionBD conectar = new ConexionBD();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    //METODO PARA EL BOTON LISTAR
    public List<Empresa> listar() {
        List<Empresa>datos = new ArrayList<>();
        String sql = "select * from empresa";
        try{
            con = conectar.conectar();
            ps = con.prepareStatement(sql);
            rs=ps.executeQuery();
            
            while (rs.next()){
                Empresa u = new Empresa ();
                u.setIdEmpresa(rs.getInt(1));
                u.setNombre(rs.getString(2));
                u.setNit(rs.getString(3));
                u.setDireccion(rs.getString(4));
                u.setTelefono(rs.getString(5));
                u.setCorreo(rs.getString(6));
                u.setFechaRegistro(rs.getString(7));
                u.setEstado(rs.getString(8));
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
    public int agregarDAO (Empresa u){
        String sql = "insert into empresa (nombre, nit, direccion, telefono, correo, fecharegistro, estado) values (?,?,?,?,?,?,?) ";
        try{
            
            con = conectar.conectar();
            ps = con.prepareStatement(sql);
            
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getNit());
            ps.setString(3, u.getDireccion());
            ps.setString(4, u.getTelefono());
            ps.setString(5, u.getCorreo());
            ps.setString(6, u.getFechaRegistro());
            ps.setString(7, u.getEstado());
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
    public int Actualizar (Empresa u) {
        String sql = "update empresa set nombre=?, nit=?, direccion=?, telefono=?, correo=?, fecharegistro=?, estado=? Where IdEmpresa=?";
        try {
            con=conectar.conectar();
            ps=con.prepareStatement(sql);
            ps.setString(1,u.getNombre());
            ps.setString(2,u.getNit());
            ps.setString(3,u.getDireccion());
            ps.setString(4,u.getTelefono());
            ps.setString(5,u.getCorreo());
            ps.setString(6,u.getFechaRegistro());
            ps.setString(7,u.getEstado());
            ps.setInt(8,u.getIdEmpresa());
           
            
            ps.executeUpdate();
        } catch (Exception e){
        }
        return 1;
    }
     //METODO PARA ELIMINAR
    public void Eliminar (int IdEmpresa){
        String sql = "delete from empresa where IdEmpresa="+IdEmpresa;
        try {
            con=conectar.conectar();
            ps=con.prepareStatement(sql);
            ps.executeUpdate();
        } catch(Exception e){
                
        } 
        
    }
}
