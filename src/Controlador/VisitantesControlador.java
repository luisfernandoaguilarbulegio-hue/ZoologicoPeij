/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Visitantes;
import Modelo.VisitantesDAO;
import Util.Validaciones;
import Vista.VistaVisitantes;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author CristianTv
 */
public class VisitantesControlador implements ActionListener {
    
    VistaVisitantes vista = new VistaVisitantes();
    Visitantes p = new Visitantes();
    VisitantesDAO control = new VisitantesDAO();
    DefaultTableModel modelo = new DefaultTableModel();
    
    public VisitantesControlador (VistaVisitantes v){
        this.vista=v;
        this.vista.btnListar.addActionListener(this); 
        this.vista.btnGuardar.addActionListener(this);
        
        //PARA EDITAR
        this.vista.btnEditar.addActionListener(this);
        this.vista.btnActualizar.addActionListener(this);
        this.vista.btnEliminar.addActionListener(this);

    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnListar) {
            listar(vista.tabla);
        }
         //Para actualizar
        if (e.getSource() == vista.btnActualizar){
            actualizar();
        } 
        //Para Agregar
        if (e.getSource() == vista.btnGuardar){
            agregar();
            listar(vista.tabla);
        }
        //PARA EL BOTON EDITAR
        if (e. getSource() == vista.btnEditar){
            editar();
        }
        // Para Eliminar
       if (e.getSource()==vista.btnEliminar){
        eliminar ();
    }
}
    public void listar(JTable tabla) {
        modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        List<Visitantes> lista = control.listar();
        Object[] object = new Object[5];
        for (int i = 0; i < lista.size(); i++) {
            object[0] = lista.get(i).getIdVisitantes();
            object[1] = lista.get(i).getNombre();
            object[2] = lista.get(i).getApellido();
            object[3] = lista.get(i).getEdad();
            object[4] = lista.get(i).getTipoEntrada();
            
            modelo.addRow(object);
        }
        vista.tabla.setModel(modelo);
    }

    public void actualizar(){
       int IdVisitantes=Integer.parseInt(vista.txtIdVisitantes.getText());
       String Nombre = vista.txtNombre.getText();
       String Apellido = vista.txtApellido.getText();
       String Edad = vista.txtEdad.getText();
       String TipoEntrada = vista.CBEntrada.getSelectedItem().toString();
       
       if (!Validaciones.validarCampoVacio(Nombre,"El nombre no puede estar vacio")){
            return;
        }
        if (!Validaciones.validarSoloLetras(Nombre,"El nombre solo puede contener letras")){
            return;
        }
       if (!Validaciones.validarLongitudCampo(Nombre,3,"El nombre tiene que tener minimo 3 caracteres")){
            return;
        }
       if (!Validaciones.validarCampoVacio(Apellido,"El apellido no puede estar vacio")){
            return;
        }
        if (!Validaciones.validarSoloLetras(Apellido,"El apellido solo puede contener letras")){
            return;
        }
        if (!Validaciones.validarLongitudCampo(Apellido,3,"El apellido tiene que tener minimo 3 caracteres")){
            return;
        }
        if (!Validaciones.validarCampoVacio(Edad,"La edad no puede estar vacia")){
            return;
        }
        if (!Validaciones.validarSoloNumeros(Edad,"La edad solo permite numeros")){
            return;
        }
        if (!Validaciones.validarNumeroHasta90(Edad,"La edad solo registra personas de 1 año hasta los 90 años")){
            return;
        }
        if (!Validaciones.validarComboBox5(TipoEntrada,"Aún no has seleccionado el tipo de entrada, ¡hazlo para continuar!")){
            return;
        }
       p.setIdVisitantes(IdVisitantes);
       p.setNombre(Nombre);
       p.setApellido(Apellido);
       p.setEdad(Edad);
       p.setTipoEntrada(TipoEntrada);
       int r = control.Actualizar(p);
       if (r==1){
           JOptionPane.showMessageDialog(vista, "Visitante actualizado");
       }else {
           JOptionPane.showMessageDialog(vista, "ERROR!!!");
       }
    }
    
        
    public void agregar(){
        String Nombre = vista.txtNombre.getText();
        String Apellido = vista.txtApellido.getText();
        String Edad = vista.txtEdad.getText();
        String TipoEntrada = vista.CBEntrada.getSelectedItem().toString();
        
        if (!Validaciones.validarCampoVacio(Nombre,"El nombre no puede estar vacio")){
            return;
        }
        if (!Validaciones.validarSoloLetras(Nombre,"El nombre solo puede contener letras")){
            return;
        }
       if (!Validaciones.validarLongitudCampo(Nombre,3,"El nombre tiene que tener minimo 3 caracteres")){
            return;
        }
       if (!Validaciones.validarCampoVacio(Apellido,"El apellido no puede estar vacio")){
            return;
        }
        if (!Validaciones.validarSoloLetras(Apellido,"El apellido solo puede contener letras")){
            return;
        }
        if (!Validaciones.validarLongitudCampo(Apellido,3,"El apellido tiene que tener minimo 3 caracteres")){
            return;
        }
        if (!Validaciones.validarCampoVacio(Edad,"La edad no puede estar vacia")){
            return;
        }
        if (!Validaciones.validarSoloNumeros(Edad,"La edad solo permite numeros")){
            return;
        }
        if (!Validaciones.validarNumeroHasta90(Edad,"La edad solo registra personas de 1 año hasta los 90 años")){
            return;
        }
        if (!Validaciones.validarComboBox5(TipoEntrada,"Aún no has seleccionado el tipo de entrada, ¡hazlo para continuar!")){
            return;
        }
        
        p.setNombre(Nombre);
        p.setApellido(Apellido);
        p.setEdad(Edad);
        p.setTipoEntrada(TipoEntrada);
        
        int r=control.agregarDAO(p);
        if (r==1){
            
            JOptionPane.showMessageDialog(vista, "Visitante Agregado Correctamente");
        }else{
            JOptionPane.showMessageDialog(vista, "ERROR!!!");

        }
        if (r==5){
          

        }
                      
        }
   
    public void editar (){
         int fila = vista.tabla.getSelectedRow();
            if(fila == -1){
                JOptionPane.showMessageDialog(vista,"Tiene q seleccionar una fila");
            }else{
                int IdVisitantes=Integer.parseInt((String)vista.tabla.getValueAt(fila, 0).toString());
                String Nombre=(String)vista.tabla.getValueAt(fila, 1);
                String Apellido=(String)vista.tabla.getValueAt(fila, 2);
                String Edad=(String)vista.tabla.getValueAt(fila, 3);
                String TipoEntrada=(String)vista.tabla.getValueAt(fila, 4).toString();
                
              if (!Validaciones.validarCampoVacio(Nombre,"El nombre no puede estar vacio")){
            return;
        }
        if (!Validaciones.validarSoloLetras(Nombre,"El nombre solo puede contener letras")){
            return;
        }
       if (!Validaciones.validarLongitudCampo(Nombre,3,"El nombre tiene que tener minimo 3 caracteres")){
            return;
        }
       if (!Validaciones.validarCampoVacio(Apellido,"El apellido no puede estar vacio")){
            return;
        }
        if (!Validaciones.validarSoloLetras(Apellido,"El apellido solo puede contener letras")){
            return;
        }
        if (!Validaciones.validarLongitudCampo(Apellido,3,"El apellido tiene que tener minimo 3 caracteres")){
            return;
        }
        if (!Validaciones.validarCampoVacio(Edad,"La edad no puede estar vacia")){
            return;
        }
        if (!Validaciones.validarSoloNumeros(Edad,"La edad solo permite numeros")){
            return;
        }
        if (!Validaciones.validarNumeroHasta90(Edad,"La edad solo registra personas de 1 año hasta los 90 años")){
            return;
        }
        if (!Validaciones.validarComboBox5(TipoEntrada,"Aún no has seleccionado el tipo de entrada, ¡hazlo para continuar!")){
            return;
        }
                
                vista.txtIdVisitantes.setText(""+IdVisitantes);
                vista.txtNombre.setText(Nombre);
                vista.txtApellido.setText(Apellido);
                vista.txtEdad.setText(Edad);
                vista.CBEntrada.setSelectedItem(TipoEntrada);
            }
           
    }
    public void eliminar (){
         int fila = vista.tabla.getSelectedRow();
           
           if (fila == -1){
               JOptionPane.showMessageDialog(vista, "Debe seleccionar una fila");
           }else{
               int id = Integer.parseInt((String)vista.tabla.getValueAt(fila,0).toString());
               control.Eliminar(id);
               JOptionPane.showMessageDialog(vista, "Visitante eliminado correctamente");
           }
       }
    
    }
