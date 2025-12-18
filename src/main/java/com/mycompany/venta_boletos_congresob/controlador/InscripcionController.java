/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.venta_boletos_congresob.controlador;

import com.mycompany.venta_boletos_congresob.dao.InscripcionDAO;
import com.mycompany.venta_boletos_congresob.modelo.Inscripcion;
import java.util.Date;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author PC
 */
public class InscripcionController {

    private final InscripcionDAO inscripcionDAO;

    public InscripcionController() {
        this.inscripcionDAO = new InscripcionDAO();
    }

    // Inscribir alumno en taller
    public boolean inscribirAlumno(int idAlumno, int idTaller) {
        // Verificar si hay cupo disponible
        if (!inscripcionDAO.verificarCupoTaller(idTaller)) {
            System.out.println("No hay cupo disponible en este taller");
            return false;
        }
        
        Inscripcion ins = new Inscripcion();
        ins.setFecha(new Date());
        ins.setIdAlumno(idAlumno);
        ins.setIdTaller(idTaller);
        return inscripcionDAO.guardar(ins);
    }

    // Verificar si alumno ya está inscrito
    public boolean alumnoYaInscrito(int idAlumno) {
        return inscripcionDAO.alumnoYaInscrito(idAlumno);
    }

    // Obtener inscripción por ID
    public Inscripcion obtenerInscripcion(int idInscripcion) {
        return inscripcionDAO.buscarPorId(idInscripcion);
    }

    // Obtener inscripción por alumno
    public Inscripcion obtenerInscripcionPorAlumno(int idAlumno) {
        return inscripcionDAO.buscarPorAlumno(idAlumno);
    }

    // Actualizar inscripción
    public boolean actualizarInscripcion(Inscripcion inscripcion) {
        return inscripcionDAO.actualizar(inscripcion);
    }

    // Cancelar inscripción
    public boolean eliminarInscripcion(int idInscripcion) {
        return inscripcionDAO.eliminar(idInscripcion);
    }

    // Verificar cupo en taller
    public boolean verificarCupoDisponible(int idTaller) {
        return inscripcionDAO.verificarCupoTaller(idTaller);
    }

    // Modelo para JTable con detalles
    public DefaultTableModel obtenerModeloTabla() {
        String[] columnas = {"ID", "Fecha", "Alumno", "Taller"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        for (Object[] fila : inscripcionDAO.listarConDetalle()) {
            modelo.addRow(fila);
        }
        return modelo;
    }
}