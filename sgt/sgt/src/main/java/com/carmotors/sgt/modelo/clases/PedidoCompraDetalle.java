/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.modelo.clases;

/**
 *
 * @author Chavez
 */
public class PedidoCompraDetalle {
    private int pedidoCompraId;
    private int repuestoId;
    private int cantidad;
    private double costoUnitario;

    public PedidoCompraDetalle() {
    }

    public PedidoCompraDetalle(int pedidoCompraId, int repuestoId, int cantidad, double costoUnitario) {
        this.pedidoCompraId = pedidoCompraId;
        this.repuestoId = repuestoId;
        this.cantidad = cantidad;
        this.costoUnitario = costoUnitario;
    }

    public int getPedidoCompraId() {
        return pedidoCompraId;
    }

    public void setPedidoCompraId(int pedidoCompraId) {
        this.pedidoCompraId = pedidoCompraId;
    }

    public int getRepuestoId() {
        return repuestoId;
    }

    public void setRepuestoId(int repuestoId) {
        this.repuestoId = repuestoId;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getCostoUnitario() {
        return costoUnitario;
    }

    public void setCostoUnitario(double costoUnitario) {
        this.costoUnitario = costoUnitario;
    }
}
