/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.venta_boletos_congresob.modelo;

import java.util.Date;

/**
 *
 * @author PC
 */
public class Boleto {

    private int idBoleto;
    private double total;
    private Date fechaCompra;
    private int idAlumno;

    public Boleto() {}

    public Boleto(int idBoleto, double total, Date fechaCompra, int idAlumno) {
        this.idBoleto = idBoleto;
        this.total = total;
        this.fechaCompra = fechaCompra;
        this.idAlumno = idAlumno;
    }

    public int getIdBoleto() {
        return idBoleto;
    }

    public void setIdBoleto(int idBoleto) {
        this.idBoleto = idBoleto;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public Date getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(Date fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    public void setIdAlumno(int idAlumno) {
        this.idAlumno = idAlumno;
    }
}
