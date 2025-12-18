/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.venta_boletos_congresob.controlador;

import com.mycompany.venta_boletos_congresob.dao.TallerDAO;
import com.mycompany.venta_boletos_congresob.modelo.Taller;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author PC
 */
public class TallerController {

    private final TallerDAO tallerDAO;

    public TallerController() {
        this.tallerDAO = new TallerDAO();
    }

    // Registrar - Crear nuevo taller
    public boolean registrarTaller(Taller taller) {
        return tallerDAO.guardar(taller);
    }

    // Listar - Obtener todos los talleres
    public List<Taller> listarTalleres() {
        return tallerDAO.listar();
    }

    // Buscar por ID - Obtener taller específico
    public Taller obtenerTaller(int idTaller) {
        return tallerDAO.buscarPorId(idTaller);
    }

    // Actualizar - Modificar datos de taller
    public boolean actualizarTaller(Taller taller) {
        return tallerDAO.actualizar(taller);
    }

    // Eliminar - Borrar taller por ID
    public boolean eliminarTaller(int idTaller) {
        return tallerDAO.eliminar(idTaller);
    }

    // Modelo para JTable - Tabla de talleres
    public DefaultTableModel obtenerModeloTabla() {
        String[] columnas = {"ID", "Nombre", "Cupo", "ID Ponente"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        for (Taller t : tallerDAO.listar()) {
            Object[] fila = {
                t.getIdTaller(),
                t.getNombre(),
                t.getCupo(),
                t.getIdPonente()
            };
            modelo.addRow(fila);
        }
        return modelo;
    }
}