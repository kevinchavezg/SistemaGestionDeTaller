/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.modelo.dao;

import com.carmotors.sgt.modelo.clases.PedidoCompra;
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
public class PedidoCompraDAO extends OperacionesDAO {

    public boolean crear(PedidoCompra p) throws SQLException {
        String sql = "INSERT INTO pedidos_compra (proveedor_id, fecha_pedido) VALUES (?, ?)";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getProveedorId());
            ps.setString(2, p.getFechaPedido());
            return ps.executeUpdate() == 1;
        }
    }

    public List<PedidoCompra> listar() throws SQLException {
        List<PedidoCompra> lista = new ArrayList<>();
        String sql = "SELECT * FROM pedidos_compra";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    public PedidoCompra buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM pedidos_compra WHERE id = ?";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
                return null;
            }
        }
    }

    public boolean actualizar(PedidoCompra p) throws SQLException {
        String sql = "UPDATE pedidos_compra SET proveedor_id = ?, fecha_pedido = ? WHERE id = ?";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getProveedorId());
            ps.setString(2, p.getFechaPedido());
            ps.setInt(3, p.getId());
            return ps.executeUpdate() == 1;
        }
    }

    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM pedidos_compra WHERE id = ?";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        }
    }

    private PedidoCompra mapear(ResultSet rs) throws SQLException {
        return new PedidoCompra(
                rs.getInt("id"),
                rs.getInt("proveedor_id"),
                rs.getString("fecha_pedido")
        );
    }
}