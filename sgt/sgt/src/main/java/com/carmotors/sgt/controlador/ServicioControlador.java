/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.controlador;

import com.carmotors.sgt.modelo.clases.Servicio;
import com.carmotors.sgt.modelo.dao.ServicioDAO;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Chavez
 */
public class ServicioControlador {
    private final ServicioDAO dao = new ServicioDAO();
    
    public List<Servicio> listar() throws SQLException{
        return dao.listar();
    }
    
    public Servicio buscar(int id) throws SQLException{
        return dao.buscarPorId(id);
    }
    
    public boolean crear(int vehiculoId, int mantenimientoTipoId, String fechaRecepcion, String fechaEntrega, String descripcionProblema, double costoMano, int estadoId) throws SQLException {
        return dao.crear(new Servicio(vehiculoId, mantenimientoTipoId, fechaRecepcion, fechaEntrega, descripcionProblema, costoMano, estadoId));
    }
    
    public boolean actualizar(int id, int vehiculoId, int mantenimientoTipoId, String fechaRecepcion, String fechaEntrega, String descripcionProblema, double costoMano, int estadoId) throws SQLException {
        return dao.actualizar(new Servicio(id, vehiculoId, mantenimientoTipoId, fechaRecepcion, fechaEntrega, descripcionProblema, costoMano, estadoId));
    }
    
    public boolean eliminar(int id) throws SQLException {
        return dao.eliminar(id);
    }
    
}
