/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

//Tiluchi es peij
import Modelo.Empresa;
import Modelo.EmpresaDAO;
import Util.Validaciones;
import Vista.VistaEmpresa;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class EmpresaControlador implements ActionListener {
    
    VistaEmpresa vista = new VistaEmpresa();
    Empresa p = new Empresa();
    EmpresaDAO control = new EmpresaDAO();
    DefaultTableModel modelo = new DefaultTableModel();
    
    public EmpresaControlador (VistaEmpresa v){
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
        List<Empresa> lista = control.listar();
        Object[] object = new Object[8];
        for (int i = 0; i < lista.size(); i++) {
            object[0] = lista.get(i).getIdEmpresa();
            object[1] = lista.get(i).getNombre();
            object[2] = lista.get(i).getNit();
            object[3] = lista.get(i).getDireccion();
            object[4] = lista.get(i).getTelefono();
            object[5] = lista.get(i).getCorreo();
            object[6] = lista.get(i).getFechaRegistro();
            object[7] = lista.get(i).getEstado();
            
            modelo.addRow(object);
        }
        vista.tabla.setModel(modelo);
    }

    public void actualizar(){
       int IdEmpresa=Integer.parseInt(vista.txtId.getText());
       String nombre = vista.txtnombre.getText();
       String nit = vista.txtnit.getText();
       String direccion = vista.txtdireccion.getText();
       String telefono = vista.txttelefono.getText();
       String correo = vista.txtcorreo.getText();
       String estado = vista.cbestado.getSelectedItem().toString();
       
        Date fecha = vista.dcfecharegistro.getDate();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String fechaRegistro = (fecha != null) ? sdf.format(fecha) : "";
       
       if (!Validaciones.validarCampoVacio(nombre,"El nombre no puede estar vacio")){
            return;
        }
       if (!Validaciones.validarSoloLetras(nombre,"El nombre solo puede contener letras")){
            return;
        }
       if (!Validaciones.validarLongitudCampo(nombre,3,"El nombre tiene que tener minimo 3 letras")){
            return;
        }
       if (!Validaciones.validarCampoVacio(nit,"El nit no puede estar vacio")){
            return;
        }
        if (!Validaciones.validarSoloNumeros(nit,"El nit solo permite ingresar numeros")){
            return;
        }
        if (!Validaciones.validarLongitudCampo(nit,8,"El nit tiene que tener minimo 8 numeros")){
            return;
        }
        if (!Validaciones.validarCampoVacio(direccion,"La direccion no puede estar vacia")){
            return;
        }
        if (!Validaciones.validarCampoVacio(telefono,"El telefono no puede estar vacio")){
            return;
        }
        if (!Validaciones.validarSoloNumeros(telefono,"El telefono solo permite ingresar numeros")){
            return;
        }
        if (!Validaciones.validarLongitudCampo(telefono,8,"El telefono tiene que tener minimo 8 numeros")){
            return;
        }
        if (!Validaciones.validarOchoNumeros(telefono,"El telefono solo puede tener 8 numeros")){
            return;
        }
        
        if (!Validaciones.validarCorreo(correo)){
            return;
        }
        if (!Validaciones.validarCampoVacio(fechaRegistro,"La fecha no puede estar vacia")){
            return;
        }
        if (!Validaciones.validarLongitudCampo(fechaRegistro,10,"La fecha no puede estar vacia")){
            return;
        }
        if (!Validaciones.validarComboBox2(estado,"Selecciona un estado para restaurar el orden en el formulario ☺️")){
            return;
        }
       
       p.setIdEmpresa(IdEmpresa);
       p.setNombre(nombre);
       p.setNit(nit);
       p.setDireccion(direccion);
       p.setTelefono(telefono);
       p.setCorreo(correo);
       p.setFechaRegistro(fechaRegistro);
       p.setEstado(estado);
       int r = control.Actualizar(p);
       if (r==1){
           JOptionPane.showMessageDialog(vista, "Empresa actualizada");
       }else {
           JOptionPane.showMessageDialog(vista, "ERROR!!!");
       }
    }
    
        
    public void agregar(){
        String nombre = vista.txtnombre.getText();
        String nit = vista.txtnit.getText();
        String direccion = vista.txtdireccion.getText();
        String telefono = vista.txttelefono.getText();
        String correo = vista.txtcorreo.getText();
        String estado = vista.cbestado.getSelectedItem().toString();
        
        Date fecha = vista.dcfecharegistro.getDate();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String fechaRegistro = (fecha != null) ? sdf.format(fecha) : "";

        
        if (!Validaciones.validarCampoVacio(nombre,"El nombre no puede estar vacio")){
            return;
        }
       if (!Validaciones.validarSoloLetras(nombre,"El nombre solo puede contener letras")){
            return;
        }
       if (!Validaciones.validarLongitudCampo(nombre,3,"El nombre tiene que tener minimo 3 letras")){
            return;
        }
       if (!Validaciones.validarCampoVacio(nit,"El nit no puede estar vacio")){
            return;
        }
        if (!Validaciones.validarSoloNumeros(nit,"El nit solo permite ingresar numeros")){
            return;
        }
        if (!Validaciones.validarLongitudCampo(nit,8,"El nit tiene que tener minimo 8 numeros")){
            return;
        }
        if (!Validaciones.validarCampoVacio(direccion,"La direccion no puede estar vacia")){
            return;
        }
        if (!Validaciones.validarCampoVacio(telefono,"El telefono no puede estar vacio")){
            return;
        }
        if (!Validaciones.validarSoloNumeros(telefono,"El telefono solo permite ingresar numeros")){
            return;
        }
        if (!Validaciones.validarLongitudCampo(telefono,8,"El telefono tiene que tener minimo 8 numeros")){
            return;
        }
        if (!Validaciones.validarOchoNumeros(telefono,"El telefono solo puede tener 8 numeros")){
            return;
        }
        
        if (!Validaciones.validarCorreo(correo)){
            return;
        }
        if (!Validaciones.validarCampoVacio(fechaRegistro,"La fecha no puede estar vacia")){
            return;
        }
        if (!Validaciones.validarLongitudCampo(fechaRegistro,10,"La fecha no puede estar vacia")){
            return;
        }
        if (!Validaciones.validarComboBox2(estado,"Selecciona un estado para restaurar el orden en el formulario ☺️")){
            return;
        }
        
        p.setNombre(nombre);
        p.setNit(nit);
        p.setDireccion(direccion);
        p.setTelefono(telefono);
        p.setCorreo(correo);
        p.setFechaRegistro(fechaRegistro);
        p.setEstado(estado);
        
        int r=control.agregarDAO(p);
        if (r==1){
            
            JOptionPane.showMessageDialog(vista, "Empresa Agregada Correctamente");
        }else{
            JOptionPane.showMessageDialog(vista, "ERROR!!!");

        }
                      
    }
   
    public void editar (){
         int fila = vista.tabla.getSelectedRow();
            if(fila == -1){
                JOptionPane.showMessageDialog(vista,"Tiene q seleccionar una fila");
            }else{
                int IdEmpresa=Integer.parseInt((String)vista.tabla.getValueAt(fila, 0).toString());
                String nombre=(String)vista.tabla.getValueAt(fila, 1);
                String nit=(String)vista.tabla.getValueAt(fila, 2);
                String direccion=(String)vista.tabla.getValueAt(fila, 3);
                String telefono=(String)vista.tabla.getValueAt(fila, 4);
                String correo=(String)vista.tabla.getValueAt(fila, 5);
                String fechaRegistro=(String)vista.tabla.getValueAt(fila, 6);
                String estado=(String)vista.tabla.getValueAt(fila, 7).toString();
                
               if (!Validaciones.validarCampoVacio(nombre,"El nombre no puede estar vacio")){
            return;
        }
       if (!Validaciones.validarSoloLetras(nombre,"El nombre solo puede contener letras")){
            return;
        }
       if (!Validaciones.validarLongitudCampo(nombre,3,"El nombre tiene que tener minimo 3 letras")){
            return;
        }
       if (!Validaciones.validarCampoVacio(nit,"El nit no puede estar vacio")){
            return;
        }
        if (!Validaciones.validarSoloNumeros(nit,"El nit solo permite ingresar numeros")){
            return;
        }
        if (!Validaciones.validarLongitudCampo(nit,8,"El nit tiene que tener minimo 8 numeros")){
            return;
        }
        if (!Validaciones.validarCampoVacio(direccion,"La direccion no puede estar vacia")){
            return;
        }
        if (!Validaciones.validarCampoVacio(telefono,"El telefono no puede estar vacio")){
            return;
        }
        if (!Validaciones.validarSoloNumeros(telefono,"El telefono solo permite ingresar numeros")){
            return;
        }
        if (!Validaciones.validarLongitudCampo(telefono,8,"El telefono tiene que tener minimo 8 numeros")){
            return;
        }
        if (!Validaciones.validarOchoNumeros(telefono,"El telefono solo puede tener 8 numeros")){
            return;
        }
        
        if (!Validaciones.validarCorreo(correo)){
            return;
        }
        if (!Validaciones.validarCampoVacio(fechaRegistro,"La fecha no puede estar vacia")){
            return;
        }
        if (!Validaciones.validarLongitudCampo(fechaRegistro,10,"La fecha no puede estar vacia")){
            return;
        }
        if (!Validaciones.validarComboBox2(estado,"Selecciona un estado para restaurar el orden en el formulario ☺️")){
            return;
        }
        
         try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date fecha = sdf.parse(fechaRegistro);
                vista.dcfecharegistro.setDate(fecha);
            } catch (Exception ex) {
                vista.dcfecharegistro.setDate(null);
            }
                
                vista.txtId.setText(""+IdEmpresa);
                vista.txtnombre.setText(nombre);
                vista.txtnit.setText(nit);
                vista.txtdireccion.setText(direccion);
                vista.txttelefono.setText(telefono);
                vista.txtcorreo.setText(correo);
                vista.cbestado.setSelectedItem(estado);
            }
           
    }
    public void eliminar (){
         int fila = vista.tabla.getSelectedRow();
           
           if (fila == -1){
               JOptionPane.showMessageDialog(vista, "Debe seleccionar una fila");
           }else{
               int IdEmpresa = Integer.parseInt((String)vista.tabla.getValueAt(fila,0).toString());
               control.Eliminar(IdEmpresa);
               JOptionPane.showMessageDialog(vista, "Empresa eliminada correctamente");
           }
       }
    
    }
    
