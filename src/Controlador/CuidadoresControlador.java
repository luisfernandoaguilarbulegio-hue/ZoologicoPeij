/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Cuidadores;
import Modelo.CuidadoresDAO;
import Util.Validaciones;
import Vista.VistaCuidadores;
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
public class CuidadoresControlador implements ActionListener {

    VistaCuidadores vista = new VistaCuidadores();
    Cuidadores p = new Cuidadores();
    CuidadoresDAO control = new CuidadoresDAO();
    DefaultTableModel modelo = new DefaultTableModel();

    public CuidadoresControlador(VistaCuidadores v) {
        this.vista = v;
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
        if (e.getSource() == vista.btnActualizar) {
            actualizar();
        }
        //Para Agregar
        if (e.getSource() == vista.btnGuardar) {
            agregar();
            listar(vista.tabla);
        }
        //PARA EL BOTON EDITAR
        if (e.getSource() == vista.btnEditar) {
            editar();
        }
        // Para Eliminar
        if (e.getSource() == vista.btnEliminar) {
            eliminar();
        }
    }

    public void listar(JTable tabla) {
        modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        List<Cuidadores> lista = control.listar();
        Object[] object = new Object[5];
        for (int i = 0; i < lista.size(); i++) {
            object[0] = lista.get(i).getIdCuidadores();
            object[1] = lista.get(i).getNombre();
            object[2] = lista.get(i).getEspecialidad();
            object[3] = lista.get(i).getTurno();
            object[4] = lista.get(i).getTelefono();

            modelo.addRow(object);
        }
        vista.tabla.setModel(modelo);
    }

    public void actualizar() {
        int IdCuidadores = Integer.parseInt(vista.txtIdCuidador.getText());
        String Nombre = vista.txtNombre.getText();
        String Especialidad = vista.CBEspecialidad.getSelectedItem().toString();
        String Turno = vista.CBTurno.getSelectedItem().toString();
        String Telefono = vista.txtTelefono.getText();

        if (!Validaciones.validarCampoVacio(Nombre, "El nombre no puede estar vacio")) {
            return;
        }
        if (!Validaciones.validarSoloLetras(Nombre, "El nombre solo puede contener letras")) {
            return;
        }
        if (!Validaciones.validarLongitudCampo(Nombre,3, "El nombre tiene que tener minimo 3 caracteres")) {
            return;
        }
        if (!Validaciones.validarComboBox3(Especialidad, "La especialidad no se va a elegir sola... ¡échale una mano y selecciona una!")) {
            return;
        }
        if (!Validaciones.validarComboBox4(Turno, "Hey, parece que olvidaste elegir el turno. ¡Dale, no toma ni un segundo!")) {
            return;
        }
        if (!Validaciones.validarCampoVacio(Telefono, "El telefono no puede estar vacio")) {
            return;
        }
        if (!Validaciones.validarSoloNumeros(Telefono, "El telefono solo permite ingresar numeros")) {
            return;
        }
        if (!Validaciones.validarLongitudCampo(Telefono,8, "El telefono tiene que tener minimo 8 caracteres")) {
            return;
        }
        if (!Validaciones.validarOchoNumeros(Telefono, "El telefono solo permite ingresar numeros")) {
            return;
        }

        p.setIdCuidadores(IdCuidadores);
        p.setNombre(Nombre);
        p.setEspecialidad(Especialidad);
        p.setTurno(Turno);
        p.setTelefono(Telefono);
        int r = control.Actualizar(p);
        if (r == 1) {
            JOptionPane.showMessageDialog(vista, "Usuario actualizado");
        } else {
            JOptionPane.showMessageDialog(vista, "ERROR!!!");
        }
    }

    public void agregar() {
        String Nombre = vista.txtNombre.getText();
        String Especialidad = vista.CBEspecialidad.getSelectedItem().toString();
        String Turno = vista.CBTurno.getSelectedItem().toString();
        String Telefono = vista.txtTelefono.getText();

        if (!Validaciones.validarCampoVacio(Nombre, "El nombre no puede estar vacio")) {
            return;
        }
        if (!Validaciones.validarSoloLetras(Nombre, "El nombre solo puede contener letras")) {
            return;
        }
        if (!Validaciones.validarLongitudCampo(Nombre,3, "El nombre tiene que tener minimo 3 caracteres")) {
            return;
        }
        if (!Validaciones.validarComboBox3(Especialidad, "La especialidad no se va a elegir sola... ¡échale una mano y selecciona una!")) {
            return;
        }
        if (!Validaciones.validarComboBox4(Turno, "Hey, parece que olvidaste elegir el turno. ¡Dale, no toma ni un segundo!")) {
            return;
        }
        if (!Validaciones.validarCampoVacio(Telefono, "El telefono no puede estar vacio")) {
            return;
        }
        if (!Validaciones.validarSoloNumeros(Telefono, "El telefono solo permite ingresar numeros")) {
            return;
        }
        if (!Validaciones.validarLongitudCampo(Telefono,8, "El telefono tiene que tener minimo 8 caracteres")) {
            return;
        }
        if (!Validaciones.validarOchoNumeros(Telefono, "El telefono tiene que tener solamente 8 numeros")) {
            return;
        }
        p.setNombre(Nombre);
        p.setEspecialidad(Especialidad);
        p.setTurno(Turno);
        p.setTelefono(Telefono);

        int r = control.agregarDAO(p);
        if (r == 1) {

            JOptionPane.showMessageDialog(vista, "Cuidador Agregado Correctamente");
        } else {
            JOptionPane.showMessageDialog(vista, "ERROR!!!");

        }
        if (r == 5) {

        }

    }

    public void editar() {
        int fila = vista.tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Tiene q seleccionar una fila");
        } else {
            int IdCuidadores = Integer.parseInt((String) vista.tabla.getValueAt(fila, 0).toString());
            String Nombre = (String) vista.tabla.getValueAt(fila, 1);
            String Especialidad = (String) vista.tabla.getValueAt(fila, 2);
            String Turno = (String) vista.tabla.getValueAt(fila, 3);
            String Telefono = (String) vista.tabla.getValueAt(fila, 4).toString();

           if (!Validaciones.validarCampoVacio(Nombre, "El nombre no puede estar vacio")) {
            return;
        }
        if (!Validaciones.validarSoloLetras(Nombre, "El nombre solo puede contener letras")) {
            return;
        }
        if (!Validaciones.validarLongitudCampo(Nombre,3, "El nombre tiene que tener minimo 3 caracteres")) {
            return;
        }
        if (!Validaciones.validarComboBox3(Especialidad, "La especialidad no se va a elegir sola... ¡échale una mano y selecciona una!")) {
            return;
        }
        if (!Validaciones.validarComboBox4(Turno, "Hey, parece que olvidaste elegir el turno. ¡Dale, no toma ni un segundo!")) {
            return;
        }
        if (!Validaciones.validarCampoVacio(Telefono, "El telefono no puede estar vacio")) {
            return;
        }
        if (!Validaciones.validarSoloNumeros(Telefono, "El telefono solo permite ingresar numeros")) {
            return;
        }
        if (!Validaciones.validarLongitudCampo(Telefono,8, "El telefono tiene que tener minimo 8 caracteres")) {
            return;
        }
        if (!Validaciones.validarOchoNumeros(Telefono, "El telefono tiene que tener solamente 8 numeros")) {
            return;
        }

            vista.txtIdCuidador.setText("" + IdCuidadores);
            vista.txtNombre.setText(Nombre);
            vista.CBEspecialidad.setSelectedItem(Especialidad);
            vista.CBTurno.setSelectedItem(Turno);
            vista.txtTelefono.setText(Telefono);
        }

    }

    public void eliminar() {
        int fila = vista.tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Debe seleccionar una fila");
        } else {
            int IdCuidadores = Integer.parseInt((String) vista.tabla.getValueAt(fila, 0).toString());
            control.Eliminar(IdCuidadores);
            JOptionPane.showMessageDialog(vista, "Cuidador eliminado correctamente");
        }
    }

}
