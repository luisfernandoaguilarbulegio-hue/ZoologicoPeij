package Controlador;

import Modelo.Usuarios;
import Modelo.UsuariosDAO;
import Util.Validaciones;
import Vista.VistaUsuarios;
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
public class UsuariosControlador implements ActionListener {
    
    VistaUsuarios vista = new VistaUsuarios();
    Usuarios p = new Usuarios();
    UsuariosDAO control = new UsuariosDAO();
    DefaultTableModel modelo = new DefaultTableModel();
    
    public UsuariosControlador (VistaUsuarios v){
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
        List<Usuarios> lista = control.listar();
        Object[] object = new Object[5];
        for (int i = 0; i < lista.size(); i++) {
            object[0] = lista.get(i).getId();
            object[1] = lista.get(i).getUsuario();
            object[2] = lista.get(i).getContraseña();
            object[3] = lista.get(i).getCorreo();
            object[4] = lista.get(i).getRol();
            
            modelo.addRow(object);
        }
        vista.tabla.setModel(modelo);
    }

    public void actualizar(){
       int id=Integer.parseInt(vista.txtId.getText());
       String usuario = vista.txtUsuario.getText();
       String contraseña = vista.txtContraseña.getText();
       String correo = vista.txtCorreo.getText();
       String rol = vista.CBRol.getSelectedItem().toString();
       
       if (!Validaciones.validarCampoVacio(usuario,"El usuario no puede estar vacio")){
            return;
        }
        if (!Validaciones.validarSoloLetras(usuario,"El usuario solo puede contener letras")){
            return;
        }
                if (!Validaciones.validarLongitudCampo(usuario,3,"El usuario tiene que tener minimo 3 caracteres")){
            return;
        }
        if (!Validaciones.validarCampoVacio(contraseña,"La contraseña no puede estar vacio")){
            return;
        }
        if (!Validaciones.validarLongitudCampo(contraseña,8,"La contraseña tiene que tener minimo 8 caracteres")){
            return;
        }
        if (!Validaciones.validarCorreo(correo)){
            return;
        }
        if (!Validaciones.validarComboBox(rol,"Aún no has elegido un rol. Por favor, selecciona una opción para continuar.")){
            return;
        }
       p.setId(id);
       p.setUsuario(usuario);
       p.setContraseña(contraseña);
       p.setCorreo(correo);
       p.setRol(rol);
       int r = control.Actualizar(p);
       if (r==1){
           JOptionPane.showMessageDialog(vista, "Usuario actualizado");
       }else {
           JOptionPane.showMessageDialog(vista, "ERROR!!!");
       }
    }
    
        
    public void agregar(){
        String usuario = vista.txtUsuario.getText();
        String contraseña = vista.txtContraseña.getText();
        String correo = vista.txtCorreo.getText();
        String rol = vista.CBRol.getSelectedItem().toString();
        
         if (!Validaciones.validarCampoVacio(usuario,"El usuario no puede estar vacio")){
            return;
        }
        if (!Validaciones.validarSoloLetras(usuario,"El usuario solo puede contener letras")){
            return;
        }
                if (!Validaciones.validarLongitudCampo(usuario,3,"El usuario tiene que tener minimo 3 caracteres")){
            return;
        }
        if (!Validaciones.validarCampoVacio(contraseña,"La contraseña no puede estar vacio")){
            return;
        }
        if (!Validaciones.validarLongitudCampo(contraseña,8,"La contraseña tiene que tener minimo 8 caracteres")){
            return;
        }
        if (!Validaciones.validarCorreo(correo)){
            return;
        }
        if (!Validaciones.validarComboBox(rol,"Aún no has elegido un rol. Por favor, selecciona una opción para continuar.")){
            return;
        }
        p.setUsuario(usuario);
        p.setContraseña(contraseña);
        p.setCorreo(correo);
        p.setRol(rol);
        
        int r=control.agregarDAO(p);
        if (r==1){
            
            JOptionPane.showMessageDialog(vista, "Usuario Agregado Correctamente");
        }else{
            JOptionPane.showMessageDialog(vista, "ERROR!!!");

        }
                      
    }
   
    public void editar (){
         int fila = vista.tabla.getSelectedRow();
            if(fila == -1){
                JOptionPane.showMessageDialog(vista,"Tiene q seleccionar una fila");
            }else{
                int id=Integer.parseInt((String)vista.tabla.getValueAt(fila, 0).toString());
                String usuario=(String)vista.tabla.getValueAt(fila, 1);
                String contraseña=(String)vista.tabla.getValueAt(fila, 2);
                String correo=(String)vista.tabla.getValueAt(fila, 3);
                String rol=(String)vista.tabla.getValueAt(fila, 4).toString();
                
                if (!Validaciones.validarCampoVacio(usuario,"El usuario no puede estar vacio")){
            return;
        }
        if (!Validaciones.validarSoloLetras(usuario,"El usuario solo puede contener letras")){
            return;
        }
                if (!Validaciones.validarLongitudCampo(usuario,3,"El usuario tiene que tener minimo 3 caracteres")){
            return;
        }
        if (!Validaciones.validarCampoVacio(contraseña,"La contraseña no puede estar vacio")){
            return;
        }
        if (!Validaciones.validarLongitudCampo(contraseña,8,"La contraseña tiene que tener minimo 8 caracteres")){
            return;
        }
        if (!Validaciones.validarCorreo(correo)){
            return;
        }
        if (!Validaciones.validarComboBox(rol,"Aún no has elegido un rol. Por favor, selecciona una opción para continuar.")){
            return;
        }
                
                vista.txtId.setText(""+id);
                vista.txtUsuario.setText(usuario);
                vista.txtContraseña.setText(contraseña);
                vista.txtCorreo.setText(correo);
                vista.CBRol.setSelectedItem(rol);
            }
           
    }
    public void eliminar (){
         int fila = vista.tabla.getSelectedRow();
           
           if (fila == -1){
               JOptionPane.showMessageDialog(vista, "Debe seleccionar una fila");
           }else{
               int id = Integer.parseInt((String)vista.tabla.getValueAt(fila,0).toString());
               control.Eliminar(id);
               JOptionPane.showMessageDialog(vista, "usuario eliminado correctamente");
           }
       }
    
    }
    
    

