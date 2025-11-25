/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class Visitantes {
    int IdVisitantes;
    String Nombre;
    String Apellido;
    String Edad;
    String TipoEntrada;
    
    public Visitantes (){
        
    }

        public Visitantes(int IdVisitantes, String Nombre, String Apellido, String Edad, String TipoEntrada) {
            this.IdVisitantes = IdVisitantes;
            this.Nombre = Nombre;
            this.Apellido = Apellido;
            this.Edad = Edad;
            this.TipoEntrada = TipoEntrada;
        }

    public int getIdVisitantes() {
        return IdVisitantes;
    }

    public void setIdVisitantes(int IdVisitantes) {
        this.IdVisitantes = IdVisitantes;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getApellido() {
        return Apellido;
    }

    public void setApellido(String Apellido) {
        this.Apellido = Apellido;
    }

    public String getEdad() {
        return Edad;
    }

    public void setEdad(String Edad) {
        this.Edad = Edad;
    }

    public String getTipoEntrada() {
        return TipoEntrada;
    }

    public void setTipoEntrada(String TipoEntrada) {
        this.TipoEntrada = TipoEntrada;
    }
  
    
 }

      


