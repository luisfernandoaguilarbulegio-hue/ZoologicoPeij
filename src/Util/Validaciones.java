/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Util;

import javax.swing.JOptionPane;

/**
 *
 * @author SISTEMAS 11
 */
public class Validaciones {
    //VALIDAR UN SOLO CAMPO VACIO
    public static boolean validarCampoVacio(String valor, String mensaje){
        if (valor == null || valor.trim().isEmpty()){
            JOptionPane.showMessageDialog(null,mensaje);
            return false;
        }
        return true;
    }
    //VALIDAR LONGITUD DE UN CAMPO
    public static boolean validarLongitudCampo(String valor,int min,String mensaje){
        if(valor == null || valor.length() < min){
            JOptionPane.showMessageDialog(null,mensaje);
            return false;
        }
        return true;
    }
    //VALIDAR QUE SOLO SE INGRESEN NUMEROS HASTA EL 90
public static boolean validarNumeroHasta90(String valor, String mensaje){
    try{
        if(valor == null || valor.trim().isEmpty()){
            JOptionPane.showMessageDialog(null, mensaje);
            return false;
        }
        int numero = Integer.parseInt(valor.trim());

        if(numero < 1 || numero > 90){
            JOptionPane.showMessageDialog(null, "Solo se permiten números entre 1 y 90");
            return false;
        }
    }catch(NumberFormatException e){
        JOptionPane.showMessageDialog(null, "Debe ingresar solo números válidos");
        return false;
    }
    return true;
}
    //VALIDAR TODOS LOS CAMPOS DE UN FORMULARIO
    public static boolean validarCamposVacios(String[] valores,String mensaje){
        for (String valor : valores){
           if(valor == null || valor.trim().isEmpty()){
            JOptionPane.showMessageDialog(null,mensaje);
            return false;
          } 
        }
        
        return true;
    }
    //VALIDAR SI ES UN CORREO ELECTRONICO
    public static boolean validarCorreo(String correo){
        String regex = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$";
        if (!correo.matches(regex)){
            JOptionPane.showMessageDialog(null, "Correo electronico no valido");
            return false;
        }
        return true;
    }
    //VALIDAR QUE SEA SOLO LETRAS
    public static boolean validarSoloLetras(String texto, String mensaje){
        if(!texto.matches("[a-zA-Z]+")){
            JOptionPane.showMessageDialog(null, mensaje);
            return false;
        }
        return true;
    }
    //VALIDAR QUE SOLO SEAN NUMEROS
    public static boolean validarSoloNumeros(String texto, String mensaje){
        if(!texto.matches("\\d+")){
            JOptionPane.showMessageDialog(null, mensaje);
            return false;
        }
        return true;
    }
    //VALIDAR 8 NUMEROS
    public static boolean validarOchoNumeros(String texto, String mensaje) {
    if (!texto.matches("\\d{8}")) {
        JOptionPane.showMessageDialog(null, mensaje);
        return false;
    }
    return true;
}

    //VALIDAR EL COMBOBOX
    public static boolean validarComboBox(String rol, String mensaje){
        if(rol == null || rol.equals("Selecciona un Rol")){
            JOptionPane.showMessageDialog(null, mensaje);
            return false;
        }
        return true;
    }
    public static boolean validarComboBox1(String SEXO, String mensaje){
        if(SEXO == null || SEXO.equals("Genero")){
            JOptionPane.showMessageDialog(null, mensaje);
            return false;
        }
        return true;
    }
    public static boolean validarComboBox3(String Especialidad, String mensaje){
        if(Especialidad == null || Especialidad.equals("Especialidad")){
            JOptionPane.showMessageDialog(null, mensaje);
            return false;
        }
        return true;
    }
    public static boolean validarComboBox4(String Turno, String mensaje){
        if(Turno == null || Turno.equals("Turno")){
            JOptionPane.showMessageDialog(null, mensaje);
            return false;
        }
        return true;
    }
    public static boolean validarComboBox5(String TipoEntrada, String mensaje){
        if(TipoEntrada == null || TipoEntrada.equals("Entrada")){
            JOptionPane.showMessageDialog(null, mensaje);
            return false;
        }
        return true;
    }
    public static boolean validarComboBox2(String estado, String mensaje){
        if(estado == null || estado.equals("EstadoEmpresa")){
            JOptionPane.showMessageDialog(null, mensaje);
            return false;
        }
        return true;
    }
    
}
