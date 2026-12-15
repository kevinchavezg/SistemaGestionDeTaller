/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.modelo.clases;

/**
 *
 * @author Chavez
 */
public class ServiciosRepuestos {
    private int servicioId;
    private int repuestoId;
    private int cantidadUsada;
    private double precioUnitarioVenta;

    public ServiciosRepuestos() {
    }

    public ServiciosRepuestos(int servicioId, int repuestoId, int cantidadUsada, double precioUnitarioVenta) {
        this.servicioId = servicioId;
        this.repuestoId = repuestoId;
        this.cantidadUsada = cantidadUsada;
        this.precioUnitarioVenta = precioUnitarioVenta;
    }

    public int getServicioId() {
        return servicioId;
    }

    public void setServicioId(int servicioId) {
        this.servicioId = servicioId;
    }

    public int getRepuestoId() {
        return repuestoId;
    }

    public void setRepuestoId(int repuestoId) {
        this.repuestoId = repuestoId;
    }

    public int getCantidadUsada() {
        return cantidadUsada;
    }

    public void setCantidadUsada(int cantidadUsada) {
        this.cantidadUsada = cantidadUsada;
    }

    public double getPrecioUnitarioVenta() {
        return precioUnitarioVenta;
    }

    public void setPrecioUnitarioVenta(double precioUnitarioVenta) {
        this.precioUnitarioVenta = precioUnitarioVenta;
    }
}


