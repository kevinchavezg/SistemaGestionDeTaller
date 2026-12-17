/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.modelo.dao;

import com.carmotors.sgt.modelo.clases.ServiciosRepuestos;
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
public class ServiciosRepuestosDAO extends OperacionesDAO {

    public boolean crear(ServiciosRepuestos sr) throws SQLException {
        String sql = "INSERT INTO servicios_repuestos (servicio_id, repuesto_id, cantidad_usada, precio_unitario_venta) VALUES (?, ?, ?, ?)";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, sr.getServicioId());
            ps.setInt(2, sr.getRepuestoId());
            ps.setInt(3, sr.getCantidadUsada());
            ps.setDouble(4, sr.getPrecioUnitarioVenta());
            return ps.executeUpdate() == 1;
        }
    }

    public List<ServiciosRepuestos> listar() throws SQLException {
        List<ServiciosRepuestos> lista = new ArrayList<>();
        String sql = "SELECT * FROM servicios_repuestos";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    public ServiciosRepuestos buscarPorIds(int servicioId, int repuestoId) throws SQLException {
        String sql = "SELECT * FROM servicios_repuestos WHERE servicio_id = ? AND repuesto_id = ?";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, servicioId);
            ps.setInt(2, repuestoId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
                return null;
            }
        }
    }
    
    public ServiciosRepuestos buscarS(int servicioId) throws SQLException {
        String sql = "SELECT * FROM servicios_repuestos WHERE servicio_id = ?";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, servicioId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
                return null;
            }
        }
    }

    public boolean actualizar(ServiciosRepuestos sr) throws SQLException {
        String sql = "UPDATE servicios_repuestos SET cantidad_usada = ?, precio_unitario_venta = ? WHERE servicio_id = ? AND repuesto_id = ?";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, sr.getCantidadUsada());
            ps.setDouble(2, sr.getPrecioUnitarioVenta());
            ps.setInt(3, sr.getServicioId());
            ps.setInt(4, sr.getRepuestoId());
            return ps.executeUpdate() == 1;
        }
    }

    public boolean eliminar(int servicioId, int repuestoId) throws SQLException {
        String sql = "DELETE FROM servicios_repuestos WHERE servicio_id = ? AND repuesto_id = ?";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, servicioId);
            ps.setInt(2, repuestoId);
            return ps.executeUpdate() == 1;
        }
    }

    private ServiciosRepuestos mapear(ResultSet rs) throws SQLException {
        return new ServiciosRepuestos(
                rs.getInt("servicio_id"),
                rs.getInt("repuesto_id"),
                rs.getInt("cantidad_usada"),
                rs.getDouble("precio_unitario_venta")
        );
    }
}