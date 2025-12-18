/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.venta_boletos_congresob.modelo;

/**
 *
 * @author PC
 */
public class Ponente {

    private int idPonente;
    private String nombre;
    private String especialidad;

    public Ponente() {}

    public Ponente(int idPonente, String nombre, String especialidad) {
        this.idPonente = idPonente;
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    public int getIdPonente() {
        return idPonente;
    }

    public void setIdPonente(int idPonente) {
        this.idPonente = idPonente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
}