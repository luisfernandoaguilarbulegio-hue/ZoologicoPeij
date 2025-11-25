/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.LoginDAO;
import Modelo.Usuarios;
import Util.Validaciones;
import Vista.VistaLogin;
import Vista.VistaMenu;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

/**
 *
 * @author SISTEMAS 11
 */
public class LoginControlador implements ActionListener{
    
    VistaLogin vista = new VistaLogin();
    LoginDAO dao = new LoginDAO();
    
    
    public LoginControlador(VistaLogin vista){
        this.vista = vista;
        this.dao = new LoginDAO();
        this.vista.btnIngresar.addActionListener(this);
    }
    
    @Override
    public void actionPerformed(ActionEvent e){
        
        if (e.getSource() == vista.btnIngresar){
            String usuario = vista.txtUsuario.getText();
            String contraseña = new String(vista.txtContraseña.getText());  
            
            if (!Validaciones.validarCampoVacio(usuario,"El usuario no puede estar vacio")){
            return;
        }
             if (!Validaciones.validarCampoVacio(contraseña,"La contraseña no puede estar vacia")){
            return;
        }
              if (!Validaciones.validarLongitudCampo(usuario,8,"La cantidad minima de caracteres es de 8")){
            return;
        }
              if (!Validaciones.validarLongitudCampo(contraseña,8,"La cantidad minima de caracteres es de 8")){
            return;
        }
            
            
            Usuarios u = dao.login(usuario, contraseña);
            
            if (u != null){
                VistaMenu v = new VistaMenu();
                v.setVisible(true);
                v.setLocationRelativeTo(v);
                vista.dispose();
            }else {
                JOptionPane.showMessageDialog(vista,"Usuario o contraseña incorrectos");
            }
        }
    }
}
