/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.controlador;

import com.carmotors.sgt.modelo.clases.PedidoCompra;
import com.carmotors.sgt.modelo.dao.PedidoCompraDAO;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Chavez
 */
public class PedidoCompraControlador {
    private final PedidoCompraDAO dao = new PedidoCompraDAO();

    public List<PedidoCompra> listar() throws SQLException {
        return dao.listar();
    }

    public PedidoCompra buscar(int id) throws SQLException {
        return dao.buscarPorId(id);
    }

    public boolean crear(int proveedorId, String fechaPedido) throws SQLException {
        return dao.crear(new PedidoCompra(proveedorId, fechaPedido));
    }

    public boolean actualizar(int id, int proveedorId, String fechaPedido) throws SQLException {
        return dao.actualizar(new PedidoCompra(id, proveedorId, fechaPedido));
    }

    public boolean eliminar(int id) throws SQLException {
        return dao.eliminar(id);
    }
}