/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.venta_boletos_congresob.controlador;

import com.mycompany.venta_boletos_congresob.dao.PonenteDAO;
import com.mycompany.venta_boletos_congresob.modelo.Ponente;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author PC
 */
public class PonenteController {

    private final PonenteDAO ponenteDAO;

    public PonenteController() {
        this.ponenteDAO = new PonenteDAO();
    }

    // Registrar - Crear nuevo ponente
    public boolean registrarPonente(Ponente ponente) {
        return ponenteDAO.guardar(ponente);
    }

    // Listar - Obtener todos los ponentes
    public List<Ponente> listarPonentes() {
        return ponenteDAO.listar();
    }

    // Buscar por ID - Obtener ponente específico
    public Ponente obtenerPonente(int idPonente) {
        return ponenteDAO.buscarPorId(idPonente);
    }

    // Buscar por nombre - Obtener ponente por nombre
    public Ponente obtenerPonentePorNombre(String nombre) {
        List<Ponente> ponentes = ponenteDAO.listar();
        for (Ponente p : ponentes) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }

    // Actualizar - Modificar datos de ponente
    public boolean actualizarPonente(Ponente ponente) {
        return ponenteDAO.actualizar(ponente);
    }

    // Eliminar - Borrar ponente
    public boolean eliminarPonente(int idPonente) {
        return ponenteDAO.eliminar(idPonente);
    }

    // Modelo para JTable - Tabla de ponentes
    public DefaultTableModel obtenerModeloTabla() {
        String[] columnas = {"ID", "Nombre", "Especialidad"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        for (Ponente p : ponenteDAO.listar()) {
            Object[] fila = {
                p.getIdPonente(),
                p.getNombre(),
                p.getEspecialidad()
            };
            modelo.addRow(fila);
        }
        return modelo;
    }

    // Obtener nombres de ponentes para ComboBox
    public String[] obtenerNombresPonentes() {
        List<Ponente> ponentes = ponenteDAO.listar();
        String[] nombres = new String[ponentes.size()];
        for (int i = 0; i < ponentes.size(); i++) {
            nombres[i] = ponentes.get(i).getNombre();
        }
        return nombres;
    }
}
