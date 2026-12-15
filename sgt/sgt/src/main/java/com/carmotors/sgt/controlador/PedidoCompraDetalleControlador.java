/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.controlador;

import com.carmotors.sgt.modelo.clases.PedidoCompraDetalle;
import com.carmotors.sgt.modelo.dao.PedidoCompraDetalleDAO;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Chavez
 */
public class PedidoCompraDetalleControlador {
    private final PedidoCompraDetalleDAO dao = new PedidoCompraDetalleDAO();

    public List<PedidoCompraDetalle> listar() throws SQLException {
        return dao.listar();
    }

    public PedidoCompraDetalle buscar(int pedidoCompraId, int repuestoId) throws SQLException {
        return dao.buscarPorIds(pedidoCompraId, repuestoId);
    }

    public boolean crear(int pedidoCompraId, int repuestoId, int cantidad, double costoUnitario) throws SQLException {
        return dao.crear(new PedidoCompraDetalle(pedidoCompraId, repuestoId, cantidad, costoUnitario));
    }

    public boolean actualizar(int pedidoCompraId, int repuestoId, int cantidad, double costoUnitario) throws SQLException {
        return dao.actualizar(new PedidoCompraDetalle(pedidoCompraId, repuestoId, cantidad, costoUnitario));
    }

    public boolean eliminar(int pedidoCompraId, int repuestoId) throws SQLException {
        return dao.eliminar(pedidoCompraId, repuestoId);
    }
}