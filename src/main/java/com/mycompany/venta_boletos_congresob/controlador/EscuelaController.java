/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.venta_boletos_congresob.controlador;

import com.mycompany.venta_boletos_congresob.dao.EscuelaDAO;
import com.mycompany.venta_boletos_congresob.modelo.Escuela;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author PC
 */
public class EscuelaController {

    private final EscuelaDAO escuelaDAO;

    public EscuelaController() {
        this.escuelaDAO = new EscuelaDAO();
    }

    // Registrar - Crear nueva escuela
    public boolean registrarEscuela(Escuela escuela) {
        return escuelaDAO.guardar(escuela);
    }

    // Listar - Obtener todas las escuelas
    public List<Escuela> listarEscuelas() {
        return escuelaDAO.listar();
    }

    // Buscar por ID - Obtener escuela específica
    public Escuela obtenerEscuela(int idEscuela) {
        return escuelaDAO.buscarPorId(idEscuela);
    }

    // Buscar por nombre - Obtener escuela por nombre
    public Escuela obtenerEscuelaPorNombre(String nombre) {
        List<Escuela> escuelas = escuelaDAO.listar();
        for (Escuela e : escuelas) {
            if (e.getNombre().equalsIgnoreCase(nombre)) {
                return e;
            }
        }
        return null;
    }

    // Actualizar - Modificar datos de escuela
    public boolean actualizarEscuela(Escuela escuela) {
        return escuelaDAO.actualizar(escuela);
    }

    // Eliminar - Borrar escuela
    public boolean eliminarEscuela(int idEscuela) {
        return escuelaDAO.eliminar(idEscuela);
    }

    // Modelo para JTable - Tabla de escuelas
    public DefaultTableModel obtenerModeloTabla() {
        String[] columnas = {"ID", "Nombre"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        for (Escuela e : escuelaDAO.listar()) {
            Object[] fila = {
                e.getIdEscuela(),
                e.getNombre()
            };
            modelo.addRow(fila);
        }
        return modelo;
    }

    // Obtener nombres de escuelas para ComboBox
    public String[] obtenerNombresEscuelas() {
        List<Escuela> escuelas = escuelaDAO.listar();
        String[] nombres = new String[escuelas.size()];
        for (int i = 0; i < escuelas.size(); i++) {
            nombres[i] = escuelas.get(i).getNombre();
        }
        return nombres;
    }
}