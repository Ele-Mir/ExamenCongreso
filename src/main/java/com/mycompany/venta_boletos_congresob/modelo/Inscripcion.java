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
public class Inscripcion {

    private int idInscripcion;
    private Date fecha;
    private int idAlumno;
    private int idTaller;

    public Inscripcion() {
    }

    public Inscripcion(int idInscripcion, Date fecha, int idAlumno, int idTaller) {
        this.idInscripcion = idInscripcion;
        this.fecha = fecha;
        this.idAlumno = idAlumno;
        this.idTaller = idTaller;
    }

    public int getIdInscripcion() {
        return idInscripcion;
    }

    public void setIdInscripcion(int idInscripcion) {
        this.idInscripcion = idInscripcion;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    public void setIdAlumno(int idAlumno) {
        this.idAlumno = idAlumno;
    }

    public int getIdTaller() {
        return idTaller;
    }

    public void setIdTaller(int idTaller) {
        this.idTaller = idTaller;
    }
}