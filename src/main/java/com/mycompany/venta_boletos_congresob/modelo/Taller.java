/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.venta_boletos_congresob.modelo;

/**
 *
 * @author PC
 */
public class Taller {

    private int idTaller;
    private String nombre;
    private int cupo;
    private int idPonente;

    public Taller() {}

    public Taller(int idTaller, String nombre, int cupo, int idPonente) {
        this.idTaller = idTaller;
        this.nombre = nombre;
        this.cupo = cupo;
        this.idPonente = idPonente;
    }

    public int getIdTaller() {
        return idTaller;
    }

    public void setIdTaller(int idTaller) {
        this.idTaller = idTaller;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCupo() {
        return cupo;
    }

    public void setCupo(int cupo) {
        this.cupo = cupo;
    }

    public int getIdPonente() {
        return idPonente;
    }

    public void setIdPonente(int idPonente) {
        this.idPonente = idPonente;
    }
}