/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import Modelo.Animales;
import Modelo.AnimalesDAO;
import Util.Validaciones;
import Vista.VistaAnimales;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author SISTEMAS 11
 */
public class AnimalesControlador implements ActionListener{
    VistaAnimales vista = new VistaAnimales();
    Animales a = new Animales();
    AnimalesDAO control = new AnimalesDAO();
    DefaultTableModel modelo = new DefaultTableModel();
    
    public AnimalesControlador (VistaAnimales v){
        this.vista=v;
        this.vista.btnLISTAR.addActionListener(this);
        this.vista.btnGUARDAR.addActionListener(this); 
        
         //PARA EDITAR
        this.vista.btnEDITAR.addActionListener(this);
        this.vista.btnACTUALIZAR.addActionListener(this);
        this.vista.btnELIMINAR.addActionListener(this);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnLISTAR) {
            listar(vista.tabla);
        }
        //PARA EL BOTON EDITAR
        if (e. getSource() == vista.btnEDITAR){
            int fila = vista.tabla.getSelectedRow();
            if(fila == -1){
                JOptionPane.showMessageDialog(vista,"Tiene q seleccionar una fila");
            }else{
                int IDANIMALES=Integer.parseInt((String)vista.tabla.getValueAt(fila, 0).toString());
                String NOMBRE=(String)vista.tabla.getValueAt(fila, 1);
                String ESPECIE=(String)vista.tabla.getValueAt(fila, 2);
                String SEXO=(String)vista.tabla.getValueAt(fila, 3);
                String NOMBRECIENTIFICO=(String)vista.tabla.getValueAt(fila, 4);
                
                if (!Validaciones.validarCampoVacio(NOMBRE,"El nombre no puede estar vacio")){
            return;
        } 
                if (!Validaciones.validarSoloLetras(NOMBRE,"El nombre solo permite ingresar letras")){
            return;
        }
                 if (!Validaciones.validarLongitudCampo(NOMBRE,3,"El nombre debe tener minimo 3 caracteres")){
            return;
        }
                 if (!Validaciones.validarCampoVacio(ESPECIE,"La especie solo puede contener letras")){
            return;
        }
             if (!Validaciones.validarSoloLetras(ESPECIE,"La especie solo puede contener letras")){
            return;
        }
             if (!Validaciones.validarLongitudCampo(ESPECIE,3,"La especie debe tener minimo 3 caract")){
            return;
        }
              if (!Validaciones.validarComboBox1(SEXO,"Seleccione una opcion antes de continuar")){
            return;
        }
              if (!Validaciones.validarCampoVacio(NOMBRECIENTIFICO,"El nombre cientifico no puede estar vacio")){
            return;
        }
              if (!Validaciones.validarSoloLetras(NOMBRECIENTIFICO,"El nombre solo puede contener letras")){
            return;
        }
              if (!Validaciones.validarLongitudCampo(NOMBRECIENTIFICO,4,"El nombre cientifico tiene que tener minimo 4 caracteres")){
            return;
        }
                
                vista.txtID.setText(""+IDANIMALES);
                vista.txtNOMBRE.setText(NOMBRE);
                vista.txtESPECIE.setText(ESPECIE);
                vista.cbSexo.setSelectedItem(SEXO);
                vista.txtNombreCientifico.setText(NOMBRECIENTIFICO);
            }
        }
        if (e.getSource() == vista.btnACTUALIZAR){
            actualizar();
        }   
             
        if (e.getSource() == vista.btnGUARDAR){ 
            agregar();
        }   
        
        if (e.getSource() == vista.btnELIMINAR){
           int fila = vista.tabla.getSelectedRow();
           
           if (fila == -1){
               JOptionPane.showMessageDialog(vista, "Debe seleccionar una fila");
           }else{
               int IDANIMALES = Integer.parseInt((String)vista.tabla.getValueAt(fila,0).toString());
               control.Eliminar(IDANIMALES);
               JOptionPane.showMessageDialog(vista, "Animal eliminado correctamente");
           }
       }
    }
     public void actualizar(){
       int IDANIMALES=Integer.parseInt(vista.txtID.getText());
       String NOMBRE = vista.txtNOMBRE.getText();
       String ESPECIE = vista.txtESPECIE.getText();
       String SEXO = vista.cbSexo.getSelectedItem().toString();
       String NOMBRECIENTIFICO = vista.txtNombreCientifico.getText();
       
       if (!Validaciones.validarCampoVacio(NOMBRE,"El nombre no puede estar vacio")){
            return;
        } 
                if (!Validaciones.validarSoloLetras(NOMBRE,"El nombre solo permite ingresar letras")){
            return;
        }
                 if (!Validaciones.validarLongitudCampo(NOMBRE,3,"El nombre debe tener minimo 3 caracteres")){
            return;
        }
                 if (!Validaciones.validarCampoVacio(ESPECIE,"La especie solo puede contener letras")){
            return;
        }
             if (!Validaciones.validarSoloLetras(ESPECIE,"La especie solo puede contener letras")){
            return;
        }
             if (!Validaciones.validarLongitudCampo(ESPECIE,3,"La especie debe tener minimo 3 caract")){
            return;
        }
              if (!Validaciones.validarComboBox1(SEXO,"Seleccione una opcion antes de continuar")){
            return;
        }
              if (!Validaciones.validarCampoVacio(NOMBRECIENTIFICO,"El nombre cientifico no puede estar vacio")){
            return;
        }
              if (!Validaciones.validarSoloLetras(NOMBRECIENTIFICO,"El nombre solo puede contener letras")){
            return;
        }
              if (!Validaciones.validarLongitudCampo(NOMBRECIENTIFICO,4,"El nombre cientifico tiene que tener minimo 4 caracteres")){
            return;
        }
       
       a.setIDANIMALES(IDANIMALES);
       a.setNOMBRE(NOMBRE);
       a.setESPECIE(ESPECIE);
       a.setSEXO(SEXO);
       a.setNOMBRECIENTIFICO(NOMBRECIENTIFICO);
       int r = control.Actualizar(a);
       if (r==1){
           JOptionPane.showMessageDialog(vista, "Animal actualizado");
       }else {
           JOptionPane.showMessageDialog(vista, "ERROR!!!");
       }
    }
    
    public void agregar(){
        String NOMBRE = vista.txtNOMBRE.getText();
        String ESPECIE = vista.txtESPECIE.getText();
        String SEXO = vista.cbSexo.getSelectedItem().toString();
        String NOMBRECIENTIFICO = vista.txtNombreCientifico.getText();
        
       if (!Validaciones.validarCampoVacio(NOMBRE,"El nombre no puede estar vacio")){
            return;
        } 
                if (!Validaciones.validarSoloLetras(NOMBRE,"El nombre solo permite ingresar letras")){
            return;
        }
                 if (!Validaciones.validarLongitudCampo(NOMBRE,3,"El nombre debe tener minimo 3 caracteres")){
            return;
        }
                 if (!Validaciones.validarCampoVacio(ESPECIE,"La especie solo puede contener letras")){
            return;
        }
             if (!Validaciones.validarSoloLetras(ESPECIE,"La especie solo puede contener letras")){
            return;
        }
             if (!Validaciones.validarLongitudCampo(ESPECIE,3,"La especie debe tener minimo 3 caract")){
            return;
        }
              if (!Validaciones.validarComboBox1(SEXO,"Seleccione una opcion antes de continuar")){
            return;
        }
              if (!Validaciones.validarCampoVacio(NOMBRECIENTIFICO,"El nombre cientifico no puede estar vacio")){
            return;
        }
              if (!Validaciones.validarSoloLetras(NOMBRECIENTIFICO,"El nombre solo puede contener letras")){
            return;
        }
              if (!Validaciones.validarLongitudCampo(NOMBRECIENTIFICO,4,"El nombre cientifico tiene que tener minimo 4 caracteres")){
            return;
        }
        
        a.setNOMBRE(NOMBRE);
        a.setESPECIE(ESPECIE);
        a.setSEXO(SEXO);
        a.setNOMBRECIENTIFICO(NOMBRECIENTIFICO);
        
        int r=control.agregarDAO(a);
        if (r==1){
            
            JOptionPane.showMessageDialog(vista, "Animal Agregado Correctamente");
        }else{
            JOptionPane.showMessageDialog(vista, "ERROR!!!");

        }
    }
    
    public void listar(JTable tabla) {
        modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        List<Animales> lista = control.listar();
        Object[] object = new Object[5];
        for (int i = 0; i < lista.size(); i++) {
            object[0] = lista.get(i).getIDANIMALES();
            object[1] = lista.get(i).getNOMBRE();
            object[2] = lista.get(i).getESPECIE();
            object[3] = lista.get(i).getSEXO();
            object[4] = lista.get(i).getNOMBRECIENTIFICO();
            
            modelo.addRow(object);
        }
        vista.tabla.setModel(modelo);
    }
}
