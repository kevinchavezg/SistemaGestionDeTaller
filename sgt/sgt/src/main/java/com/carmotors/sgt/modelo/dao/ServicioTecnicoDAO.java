/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.modelo.dao;

import com.carmotors.sgt.modelo.clases.ServicioTecnico;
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
public class ServicioTecnicoDAO extends OperacionesDAO {

    public boolean crear(ServicioTecnico st) throws SQLException {
        String sql = "INSERT INTO servicios_tecnicos (servicio_id, tecnico_id, horas_trabajadas) VALUES (?, ?, ?)";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, st.getServicioId());
            ps.setInt(2, st.getTecnicoId());
            ps.setDouble(3, st.getHorasTrabajadas());
            return ps.executeUpdate() == 1;
        }
    }

    public List<ServicioTecnico> listar() throws SQLException {
        List<ServicioTecnico> lista = new ArrayList<>();
        String sql = "SELECT * FROM servicios_tecnicos";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    public ServicioTecnico buscarPorIds(int servicioId, int tecnicoId) throws SQLException {
        String sql = "SELECT * FROM servicios_tecnicos WHERE servicio_id = ? AND tecnico_id = ?";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, servicioId);
            ps.setInt(2, tecnicoId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
                return null;
            }
        }
    }

    public boolean actualizar(ServicioTecnico st) throws SQLException {
        String sql = "UPDATE servicios_tecnicos SET horas_trabajadas = ? WHERE servicio_id = ? AND tecnico_id = ?";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, st.getHorasTrabajadas());
            ps.setInt(2, st.getServicioId());
            ps.setInt(3, st.getTecnicoId());
            return ps.executeUpdate() == 1;
        }
    }

    public boolean eliminar(int servicioId, int tecnicoId) throws SQLException {
        String sql = "DELETE FROM servicios_tecnicos WHERE servicio_id = ? AND tecnico_id = ?";
        try (Connection con = obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, servicioId);
            ps.setInt(2, tecnicoId);
            return ps.executeUpdate() == 1;
        }
    }

    private ServicioTecnico mapear(ResultSet rs) throws SQLException {
        return new ServicioTecnico(
                rs.getInt("servicio_id"),
                rs.getInt("tecnico_id"),
                rs.getDouble("horas_trabajadas")
        );
    }
}