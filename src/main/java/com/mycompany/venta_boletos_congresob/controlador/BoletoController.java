/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.venta_boletos_congresob.controlador;

import com.mycompany.venta_boletos_congresob.dao.BoletoDAO;
import com.mycompany.venta_boletos_congresob.modelo.Boleto;
import java.util.Date;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author PC
 */
public class BoletoController {

    private final BoletoDAO boletoDAO;

    public BoletoController() {
        this.boletoDAO = new BoletoDAO();
    }

    // Registrar - Vender boleto a alumno
    public boolean venderBoleto(double total, int idAlumno) {
        Boleto boleto = new Boleto();
        boleto.setTotal(total);
        boleto.setFechaCompra(new Date());
        boleto.setIdAlumno(idAlumno);
        return boletoDAO.guardar(boleto);
    }

    // Listar - Obtener todos los boletos
    public List<Boleto> listarBoletos() {
        return boletoDAO.listar();
    }

    // Buscar por ID - Obtener boleto específico
    public Boleto obtenerBoleto(int idBoleto) {
        return boletoDAO.buscarPorId(idBoleto);
    }

    // Buscar por alumno - Ver si alumno ya tiene boleto
    public Boleto obtenerBoletoPorAlumno(int idAlumno) {
        return boletoDAO.buscarPorAlumno(idAlumno);
    }

    // Actualizar - Modificar datos de boleto
    public boolean actualizarBoleto(Boleto boleto) {
        return boletoDAO.actualizar(boleto);
    }

    // Eliminar - Cancelar boleto
    public boolean eliminarBoleto(int idBoleto) {
        return boletoDAO.eliminar(idBoleto);
    }

    // Modelo para JTable - Tabla de boletos
    public DefaultTableModel obtenerModeloTabla() {
        String[] columnas = {"ID", "Total", "Fecha Compra", "ID Alumno"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        for (Boleto b : boletoDAO.listar()) {
            Object[] fila = {
                b.getIdBoleto(),
                b.getTotal(),
                b.getFechaCompra(),
                b.getIdAlumno()
            };
            modelo.addRow(fila);
        }
        return modelo;
    }

    // Método útil para calcular total con descuentos, etc.
    public double calcularTotalConIVA(double subtotal) {
        double iva = 0.16; // 16% IVA
        return subtotal * (1 + iva);
    }
}