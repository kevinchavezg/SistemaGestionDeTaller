/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.modelo.dao;

import com.carmotors.sgt.modelo.clases.Factura;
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
public class FacturaDAO extends OperacionesDAO{
    public boolean crear(Factura f) throws SQLException {
        String sql = "INSERT INTO facturas (servicio_id, fecha_emision, total_respuestos, total_mano_obra, impuestos, total_final) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, f.getServicioId());
            ps.setString(2, f.getFechaEmision());
            ps.setDouble(3, f.getTotalRepuestos());
            ps.setDouble(4, f.getTotalMano());
            ps.setDouble(5, f.getImpuestos());
            ps.setDouble(6, f.getTotal());
            return ps.executeUpdate() == 1;
        }
    }

    public List<Factura> listar() throws SQLException {
        List<Factura> lista = new ArrayList<>();
        String sql = "SELECT * FROM facturas";

        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    private Factura mapear(ResultSet rs) throws SQLException{
        return new Factura(rs.getInt("id"), rs.getInt("servicio_id"), rs.getString("fecha_emision"), rs.getDouble("total_respuestos"), rs.getDouble("total_mano_obra"), rs.getDouble("impuestos"), rs.getDouble("total"));
    }
    
    public Factura buscarPorId(int id) throws SQLException{
        String sql = "SELECT * FROM facturas WHERE id = ?";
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
    
    public boolean actualizar(Factura f) throws SQLException {
        String sql = "UPDATE facturas SET servicio_id=?, fecha_emision=?, total_respuestos=?, total_mano_obra=?, impuestos=?, total_final=? WHERE id=?";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, f.getServicioId());
            ps.setString(2, f.getFechaEmision());
            ps.setDouble(3, f.getTotalRepuestos());
            ps.setDouble(4, f.getTotalMano());
            ps.setDouble(5, f.getImpuestos());
            ps.setDouble(6, f.getTotal());
            ps.setInt(7, f.getId());
            return ps.executeUpdate() == 1;
        }
    }
    
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM facturas WHERE id = ?";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        }
    }
    
    
}
