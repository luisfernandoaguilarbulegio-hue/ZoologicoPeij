/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class Cuidadores {
    int IdCuidadores;
    String Nombre;
    String Especialidad;
    String Turno;
    String Telefono ;
    
    public Cuidadores (){
        
    }

    public Cuidadores (int IdCuidadores, String Nombre, String Especialidad, String Turno, String Telefono) {
        this.IdCuidadores = IdCuidadores;
        this.Nombre = Nombre;
        this.Especialidad = Especialidad;
        this.Turno = Turno;
        this.Telefono = Telefono;
    }

    public int getIdCuidadores() {
        return IdCuidadores;
    }

    public void setIdCuidadores(int IdCuidadores) {
        this.IdCuidadores = IdCuidadores;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getEspecialidad() {
        return Especialidad;
    }

    public void setEspecialidad(String Especialidad) {
        this.Especialidad = Especialidad;
    }

    public String getTurno() {
        return Turno;
    }

    public void setTurno(String Turno) {
        this.Turno = Turno;
    }

    public String getTelefono() {
        return Telefono;
    }

    public void setTelefono(String Telefono) {
        this.Telefono = Telefono;
    }
    
}  
