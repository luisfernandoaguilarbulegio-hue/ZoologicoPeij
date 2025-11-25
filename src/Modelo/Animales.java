/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;


public class Animales {
    int IDANIMALES;
    String NOMBRE;
    String ESPECIE;
    String SEXO; 
    String NOMBRECIENTIFICO;
    
public Animales (){
        
    }

    public Animales(int IDANIMALES, String NOMBRE, String ESPECIE, String SEXO, String NOMBRECIENTIFICO) {
        this.IDANIMALES = IDANIMALES;
        this.NOMBRE = NOMBRE;
        this.ESPECIE = ESPECIE;
        this.SEXO = SEXO;
        this.NOMBRECIENTIFICO = NOMBRECIENTIFICO;
    }
    
    public int getIDANIMALES() {
        return IDANIMALES;
    }

    public void setIDANIMALES(int IDANIMALES) {
        this.IDANIMALES = IDANIMALES;
    }

    public String getNOMBRE() {
        return NOMBRE;
    }

    public void setNOMBRE(String NOMBRE) {
        this.NOMBRE = NOMBRE;
    }

    public String getESPECIE() {
        return ESPECIE;
    }

    public void setESPECIE(String ESPECIE) {
        this.ESPECIE = ESPECIE;
    }

    public String getSEXO() {
        return SEXO;
    }

    public void setSEXO(String SEXO) {
        this.SEXO = SEXO;
    }
    
    public String getNOMBRECIENTIFICO() {
        return NOMBRECIENTIFICO;
    }

    public void setNOMBRECIENTIFICO(String NOMBRECIENTIFICO) {
        this.NOMBRECIENTIFICO = NOMBRECIENTIFICO;
    }
    
    
}
