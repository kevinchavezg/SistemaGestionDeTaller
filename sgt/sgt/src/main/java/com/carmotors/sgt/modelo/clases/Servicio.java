/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.modelo.clases;
/**
 *
 * @author Chavez
 */
public class Servicio {
    private int id;
    private int vehiculoId;
    private int mantenimientoTipoId;
    private String fechaRecepcion;
    private String fechaEntrega;
    private String descripcionProblema;
    private double costoMano;
    private int estadoId;
    
    
    public Servicio(){
        
    }

    public Servicio(int id, int vehiculoId, int mantenimientoTipoId, String fechaRecepcion, String fechaEntrega, String descripcionProblema, double costoMano, int estadoId) {
        this.id = id;
        this.vehiculoId = vehiculoId;
        this.mantenimientoTipoId = mantenimientoTipoId;
        this.fechaRecepcion = fechaRecepcion;
        this.fechaEntrega = fechaEntrega;
        this.descripcionProblema = descripcionProblema;
        this.costoMano = costoMano;
        this.estadoId = estadoId;
    }

    public Servicio(int vehiculoId, int mantenimientoTipoId, String fechaRecepcion, String fechaEntrega, String descripcionProblema, double costoMano, int estadoId) {
        this.vehiculoId = vehiculoId;
        this.mantenimientoTipoId = mantenimientoTipoId;
        this.fechaRecepcion = fechaRecepcion;
        this.fechaEntrega = fechaEntrega;
        this.descripcionProblema = descripcionProblema;
        this.costoMano = costoMano;
        this.estadoId = estadoId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getVehiculoId() {
        return vehiculoId;
    }

    public void setVehiculoId(int vehiculoId) {
        this.vehiculoId = vehiculoId;
    }

    public int getMantenimientoTipoId() {
        return mantenimientoTipoId;
    }

    public void setMantenimientoTipoId(int mantenimientoTipoId) {
        this.mantenimientoTipoId = mantenimientoTipoId;
    }

    public String getFechaRecepcion() {
        return fechaRecepcion;
    }

    public void setFechaRecepcion(String fechaRecepcion) {
        this.fechaRecepcion = fechaRecepcion;
    }

    public String getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(String fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public String getDescripcionProblema() {
        return descripcionProblema;
    }

    public void setDescripcionProblema(String descripcionProblema) {
        this.descripcionProblema = descripcionProblema;
    }

    public double getCostoMano() {
        return costoMano;
    }

    public void setCostoMano(double costoMano) {
        this.costoMano = costoMano;
    }

    public int getEstadoId() {
        return estadoId;
    }

    public void setEstadoId(int estadoId) {
        this.estadoId = estadoId;
    }

    
}


