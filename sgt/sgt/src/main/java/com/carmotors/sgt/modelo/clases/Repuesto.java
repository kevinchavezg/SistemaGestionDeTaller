/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.modelo.clases;

/**
 *
 * @author Chavez
 */
public class Repuesto {
    private int id;
    private String nombre;
    private int repuestoTipoId;
    private int proveedorId;
    private double precioCompra;
    private double precioVenta;
    private int cantidadStock;
    private int stockMinimo;
    private int cantidadReservada;
    
    public Repuesto(){
        
    }

    public Repuesto(int id, String nombre, int repuestoTipoId, int proveedorId, double precioCompra, double precioVenta, int cantidadStock, int stockMinimo) {
        this.id = id;
        this.nombre = nombre;
        this.repuestoTipoId = repuestoTipoId;
        this.proveedorId = proveedorId;
        this.precioCompra = precioCompra;
        this.precioVenta = precioVenta;
        this.cantidadStock = cantidadStock;
        this.stockMinimo = stockMinimo;
    }

    public Repuesto(String nombre, int repuestoTipoId, int proveedorId, double precioCompra, double precioVenta, int cantidadStock, int stockMinimo) {
        this.nombre = nombre;
        this.repuestoTipoId = repuestoTipoId;
        this.proveedorId = proveedorId;
        this.precioCompra = precioCompra;
        this.precioVenta = precioVenta;
        this.cantidadStock = cantidadStock;
        this.stockMinimo = stockMinimo;
    }

      
    public boolean estaBajoStock() {
        return cantidadStock <= stockMinimo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getRepuestoTipoId() {
        return repuestoTipoId;
    }

    public void setRepuestoTipoId(int repuestoTipoId) {
        this.repuestoTipoId = repuestoTipoId;
    }

    public int getProveedorId() {
        return proveedorId;
    }

    public void setProveedorId(int proveedorId) {
        this.proveedorId = proveedorId;
    }

    public double getPrecioCompra() {
        return precioCompra;
    }

    public void setPrecioCompra(double precioCompra) {
        this.precioCompra = precioCompra;
    }

    public double getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta;
    }

    public int getCantidadStock() {
        return cantidadStock;
    }

    public void setCantidadStock(int cantidadStock) {
        this.cantidadStock = cantidadStock;
    }

    public int getStockMinimo() {
        return stockMinimo;
    }

    public void setStockMinimo(int stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

    public int getCantidadReservada() {
        return cantidadReservada;
    }

    public void setCantidadReservada(int cantidadReservada) {
        this.cantidadReservada = cantidadReservada;
    }

    
}


