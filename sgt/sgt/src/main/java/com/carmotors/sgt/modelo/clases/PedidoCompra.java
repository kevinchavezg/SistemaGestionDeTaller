/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.modelo.clases;

/**
 *
 * @author Chavez
 */
public class PedidoCompra {
    private int id;
    private int proveedorId;
    private String fechaPedido;

    public PedidoCompra() {
    }

    public PedidoCompra(int id, int proveedorId, String fechaPedido) {
        this.id = id;
        this.proveedorId = proveedorId;
        this.fechaPedido = fechaPedido;
    }

    public PedidoCompra(int proveedorId, String fechaPedido) {
        this.proveedorId = proveedorId;
        this.fechaPedido = fechaPedido;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getProveedorId() {
        return proveedorId;
    }

    public void setProveedorId(int proveedorId) {
        this.proveedorId = proveedorId;
    }

    public String getFechaPedido() {
        return fechaPedido;
    }

    public void setFechaPedido(String fechaPedido) {
        this.fechaPedido = fechaPedido;
    }
}