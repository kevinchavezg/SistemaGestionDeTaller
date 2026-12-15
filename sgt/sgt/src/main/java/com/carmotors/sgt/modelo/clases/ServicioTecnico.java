/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.modelo.clases;

/**
 *
 * @author Chavez
 */
public class ServicioTecnico {
    private int servicioId;
    private int tecnicoId;
    private double horasTrabajadas;

    public ServicioTecnico() {
    }

    public ServicioTecnico(int servicioId, int tecnicoId, double horasTrabajadas) {
        this.servicioId = servicioId;
        this.tecnicoId = tecnicoId;
        this.horasTrabajadas = horasTrabajadas;
    }

    public int getServicioId() {
        return servicioId;
    }

    public void setServicioId(int servicioId) {
        this.servicioId = servicioId;
    }

    public int getTecnicoId() {
        return tecnicoId;
    }

    public void setTecnicoId(int tecnicoId) {
        this.tecnicoId = tecnicoId;
    }

    public double getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(double horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }
}
