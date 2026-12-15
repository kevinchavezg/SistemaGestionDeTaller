/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.modelo.dao;

import com.carmotors.sgt.modelo.clases.Repuesto;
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
public class RepuestoDAO extends OperacionesDAO{
    public boolean crear(Repuesto r) throws SQLException {
        String sql = "INSERT INTO repuestos (nombre, repuesto_tipo_id, proveedor_id, precio_compra, precio_venta, cantidad_stock, stock_minimo) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, r.getNombre());
            ps.setInt(2, r.getRepuestoTipoId());
            ps.setInt(3, r.getProveedorId());
            ps.setDouble(4, r.getPrecioCompra());
            ps.setDouble(5, r.getPrecioVenta());
            ps.setInt(6, r.getCantidadStock());
            ps.setInt(7, r.getStockMinimo());
            return ps.executeUpdate() == 1;
        }
    }

    public List<Repuesto> listar() throws SQLException {
        List<Repuesto> lista = new ArrayList<>();
        String sql = "SELECT * FROM repuestos";

        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    private Repuesto mapear(ResultSet rs) throws SQLException{
        return new Repuesto(rs.getInt("id"), rs.getString("nombre"), rs.getInt("repuesto_tipo_id"), rs.getInt("proveedor_id"), rs.getDouble("precio_compra"), rs.getDouble("precio_venta"), rs.getInt("cantidad_stock"), rs.getInt("stock_minimo"));
    }
    
    public Repuesto buscarPorId(int id) throws SQLException{
        String sql = "SELECT * FROM repuestos WHERE id = ?";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()){
                if (rs.next()){
                    return mapear(rs);
                }
                return null;
            }
        }
    }
    
    public boolean actualizar(Repuesto r) throws SQLException {
        String sql = "UPDATE repuestos SET nombre=?, repuesto_tipo_id=?, proveedor_id=?, precio_compra=?, precio_venta=?, cantidad_stock=?, stock_minimo=? WHERE id=?";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, r.getNombre());
            ps.setInt(2, r.getRepuestoTipoId());
            ps.setInt(3, r.getProveedorId());
            ps.setDouble(4, r.getPrecioCompra());
            ps.setDouble(5, r.getPrecioVenta());
            ps.setInt(6, r.getCantidadStock());
            ps.setInt(7, r.getStockMinimo());
            ps.setInt(8, r.getId());
            return ps.executeUpdate() == 1;
        }
    }
    
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM repuestos WHERE id = ?";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        }
    }
    
    public void descontarStock(Connection conn, int repuestoId, int cantidad) throws SQLException {
        String sql = "UPDATE repuestos SET cantidad_stock = cantidad_stock - ? " +
                     "WHERE id = ? AND cantidad_stock >= ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, cantidad);
            ps.setInt(2, repuestoId);
            ps.setInt(3, cantidad);
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new SQLException("Stock insuficiente para el repuesto ID " + repuestoId);
            }
        }
    }
}
