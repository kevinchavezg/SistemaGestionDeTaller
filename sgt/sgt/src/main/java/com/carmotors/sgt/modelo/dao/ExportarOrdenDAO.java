/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.modelo.dao;

import com.carmotors.sgt.modelo.clases.Exportar;
import com.carmotors.sgt.modelo.clases.Servicio;
import com.carmotors.sgt.modelo.clases.ServiciosRepuestos;
import com.carmotors.sgt.modelo.clases.ServicioTecnico;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
/**
 *
 * @author Chavez
 */
public class ExportarOrdenDAO extends OperacionesDAO{
    
    private Exportar mapear(ResultSet rs) throws SQLException{
        return new Exportar(rs.getInt("id"), rs.getString("nombre"), rs.getString("placa"), rs.getString("marca"), rs.getString("modelo"), rs.getString("descripcion"));
    }
    
    public Exportar mostrar(int id) throws SQLException{
        String sql = "SELECT s.id as id, c.nombre as nombre, v.placa as placa, v.marca	as marca, v.modelo as modelo, s.descripcion_problema as descripcion FROM servicios s inner join vehiculos v on v.id = s.vehiculo_id inner join clientes c on c.id = v.cliente_id where s.id = ?";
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
}
