/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.venta_boletos_congresob.controlador;


import com.mycompany.venta_boletos_congresob.dao.AlumnoDAO;
import com.mycompany.venta_boletos_congresob.modelo.Alumno;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author PC
 */
public class AlumnoController {

    private final AlumnoDAO alumnoDAO;

    public AlumnoController() {
        this.alumnoDAO = new AlumnoDAO();
    }

    // Registrar - Crear nuevo alumno
    public boolean registrarAlumno(Alumno alumno) {
        return alumnoDAO.guardar(alumno);
    }

    // Listar - Obtener todos los alumnos
    public List<Alumno> listarAlumnos() {
        return alumnoDAO.listar();
    }

    // Buscar por ID - Obtener alumno específico
    public Alumno obtenerAlumno(int idAlumno) {
        return alumnoDAO.buscarPorId(idAlumno);
    }

    // Actualizar - Modificar datos de alumno
    public boolean actualizarAlumno(Alumno alumno) {
        return alumnoDAO.actualizar(alumno);
    }

    // Eliminar - Borrar alumno por ID
    public boolean eliminarAlumno(int idAlumno) {
        return alumnoDAO.eliminar(idAlumno);
    }

    // Modelo para JTable - Tabla de alumnos
    public DefaultTableModel obtenerModeloTabla() {
        String[] columnas = {"ID", "Nombre", "Apellidos", "Correo", "Teléfono", "ID Escuela"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false; // Tabla no editable directamente
            }
        };

        for (Alumno a : alumnoDAO.listar()) {
            Object[] fila = {
                a.getIdAlumno(),
                a.getNombre(),
                a.getApellidos(),
                a.getCorreo(),
                a.getTelefono(),
                a.getIdEscuela()
            };
            modelo.addRow(fila);
        }
        return modelo;
    }
}