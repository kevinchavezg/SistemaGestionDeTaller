/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.modelo.clases;

/**
 *
 * @author Chavez
 */
public class Factura {
    private int id;
    private int servicioId;
    private String fechaEmision;
    private double totalRepuestos;
    private double totalMano;
    private double impuestos;
    private double total;
    
    
    public Factura(){
        
    }

    public Factura(int id, int servicioId, String fechaEmision, double totalRepuestos, double totalMano, double impuestos, double total) {
        this.id = id;
        this.servicioId = servicioId;
        this.fechaEmision = fechaEmision;
        this.totalRepuestos = totalRepuestos;
        this.totalMano = totalMano;
        this.impuestos = impuestos;
        this.total = total;
    }

    public Factura(int servicioId, String fechaEmision, double totalRepuestos, double totalMano, double impuestos, double total) {
        this.servicioId = servicioId;
        this.fechaEmision = fechaEmision;
        this.totalRepuestos = totalRepuestos;
        this.totalMano = totalMano;
        this.impuestos = impuestos;
        this.total = total;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getServicioId() {
        return servicioId;
    }

    public void setServicioId(int servicioId) {
        this.servicioId = servicioId;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(String fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public double getTotalRepuestos() {
        return totalRepuestos;
    }

    public void setTotalRepuestos(double totalRepuestos) {
        this.totalRepuestos = totalRepuestos;
    }

    public double getTotalMano() {
        return totalMano;
    }

    public void setTotalMano(double totalMano) {
        this.totalMano = totalMano;
    }

    public double getImpuestos() {
        return impuestos;
    }

    public void setImpuestos(double impuestos) {
        this.impuestos = impuestos;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    
}


