/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.ReportesDAO;
import Vista.VistaReportes;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ReportesControlador implements ActionListener{
    VistaReportes vista;
    ReportesDAO modelo = new ReportesDAO();
    
    public ReportesControlador(VistaReportes v){
        this.vista = v;
        this.vista.btnUsuarios.addActionListener(this);
        this.vista.btnAnimales.addActionListener(this);
        this.vista.btnCuidadores.addActionListener(this);
        this.vista.btnVisitantes.addActionListener(this);
    }
    
    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == vista.btnUsuarios){
            modelo.generarReporte("ReporteUsuarios");
        }
        if(e.getSource() == vista.btnAnimales){
            modelo.generarReporte("ReportesAnimales");
        }
        if(e.getSource() == vista.btnCuidadores){
            modelo.generarReporte("ReportesCuidadores");
        }
        if(e.getSource() == vista.btnVisitantes){
            modelo.generarReporte("ReportesVisitantes");
        }
    }
}
