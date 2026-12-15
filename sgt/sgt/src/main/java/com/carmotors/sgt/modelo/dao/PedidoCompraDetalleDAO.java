/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.modelo.dao;

import com.carmotors.sgt.modelo.clases.PedidoCompraDetalle;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Chavez
 */
public class PedidoCompraDetalleDAO extends OperacionesDAO {

    public boolean crear(PedidoCompraDetalle d) throws SQLException {
        String sql = "INSERT INTO pedidos_compra_detalle (pedido_compra_id, repuesto_id, cantidad, costo_unitario) VALUES (?, ?, ?, ?)";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, d.getPedidoCompraId());
            ps.setInt(2, d.getRepuestoId());
            ps.setInt(3, d.getCantidad());
            ps.setDouble(4, d.getCostoUnitario());
            return ps.executeUpdate() == 1;
        }
    }

    public List<PedidoCompraDetalle> listar() throws SQLException {
        List<PedidoCompraDetalle> lista = new ArrayList<>();
        String sql = "SELECT * FROM pedidos_compra_detalle";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    public PedidoCompraDetalle buscarPorIds(int pedidoCompraId, int repuestoId) throws SQLException {
        String sql = "SELECT * FROM pedidos_compra_detalle WHERE pedido_compra_id = ? AND repuesto_id = ?";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, pedidoCompraId);
            ps.setInt(2, repuestoId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
                return null;
            }
        }
    }

    public boolean actualizar(PedidoCompraDetalle d) throws SQLException {
        String sql = "UPDATE pedidos_compra_detalle SET cantidad = ?, costo_unitario = ? WHERE pedido_compra_id = ? AND repuesto_id = ?";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, d.getCantidad());
            ps.setDouble(2, d.getCostoUnitario());
            ps.setInt(3, d.getPedidoCompraId());
            ps.setInt(4, d.getRepuestoId());
            return ps.executeUpdate() == 1;
        }
    }

    public boolean eliminar(int pedidoCompraId, int repuestoId) throws SQLException {
        String sql = "DELETE FROM pedidos_compra_detalle WHERE pedido_compra_id = ? AND repuesto_id = ?";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, pedidoCompraId);
            ps.setInt(2, repuestoId);
            return ps.executeUpdate() == 1;
        }
    }

    private PedidoCompraDetalle mapear(ResultSet rs) throws SQLException {
        return new PedidoCompraDetalle(
                rs.getInt("pedido_compra_id"),
                rs.getInt("repuesto_id"),
                rs.getInt("cantidad"),
                rs.getDouble("costo_unitario")
        );
    }
}