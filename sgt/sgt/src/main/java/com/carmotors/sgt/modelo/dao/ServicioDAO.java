/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.modelo.dao;

import com.carmotors.sgt.modelo.clases.Servicio;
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
public class ServicioDAO extends OperacionesDAO{
    public boolean crear(Servicio s) throws SQLException {
        String sql = "INSERT INTO servicios (vehiculo_id, mantenimiento_tipo_id, fecha_recepcion, fecha_entrega, descripcion_problema, costo_mano_obra, estado_id) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, s.getVehiculoId());
            ps.setInt(2, s.getMantenimientoTipoId());
            ps.setString(3, s.getFechaRecepcion());
            ps.setString(4, s.getFechaEntrega());
            ps.setString(5, s.getDescripcionProblema());
            ps.setDouble(6, s.getCostoMano());
            ps.setInt(7, s.getEstadoId());
            
            return ps.executeUpdate() == 1;
        }
    }

    public List<Servicio> listar() throws SQLException {
        List<Servicio> lista = new ArrayList<>();
        String sql = "SELECT * FROM servicios";

        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    private Servicio mapear(ResultSet rs) throws SQLException{
        return new Servicio(rs.getInt("id"), rs.getInt("vehiculo_id"), rs.getInt("mantenimiento_tipo_id"), rs.getString("fecha_recepcion"), rs.getString("fecha_entrega"), rs.getString("descripcion_problema"), rs.getDouble("costo_mano_obra"), rs.getInt("estado_id"));
    }
    
    public Servicio buscarPorId(int id) throws SQLException{
        String sql = "SELECT * FROM servicios WHERE id = ?";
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
    
    public boolean actualizar(Servicio s) throws SQLException {
        String sql = "UPDATE servicios SET vehiculo_id=?, mantenimiento_tipo_id=?, fecha_recepcion=?, fecha_entrega=?, descripcion_problema=?, costo_mano_obra=?, estado_id=? WHERE id=?";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, s.getVehiculoId());
            ps.setInt(2, s.getMantenimientoTipoId());
            ps.setString(3, s.getFechaRecepcion());
            ps.setString(4, s.getFechaEntrega());
            ps.setString(5, s.getDescripcionProblema());
            ps.setDouble(6, s.getCostoMano());
            ps.setInt(7, s.getEstadoId());
            ps.setInt(8, s.getId());
            return ps.executeUpdate() == 1;
        }
    }
    
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM servicios WHERE id = ?";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        }
    }
    
    
}
