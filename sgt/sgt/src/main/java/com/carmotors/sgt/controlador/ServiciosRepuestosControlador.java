/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.controlador;

import com.carmotors.sgt.modelo.clases.ServiciosRepuestos;
import com.carmotors.sgt.modelo.dao.ServiciosRepuestosDAO;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Chavez
 */
public class ServiciosRepuestosControlador {
    private final ServiciosRepuestosDAO dao = new ServiciosRepuestosDAO();

    public List<ServiciosRepuestos> listar() throws SQLException {
        return dao.listar();
    }

    public ServiciosRepuestos buscar(int servicioId, int repuestoId) throws SQLException {
        return dao.buscarPorIds(servicioId, repuestoId);
    }
    
    public ServiciosRepuestos buscars(int servicioId) throws SQLException {
        return dao.buscarS(servicioId);
    }

    public boolean crear(int servicioId, int repuestoId, int cantidadUsada, double precioUnitarioVenta) throws SQLException {
        return dao.crear(new ServiciosRepuestos(servicioId, repuestoId, cantidadUsada, precioUnitarioVenta));
    }

    public boolean actualizar(int servicioId, int repuestoId, int cantidadUsada, double precioUnitarioVenta) throws SQLException {
        return dao.actualizar(new ServiciosRepuestos(servicioId, repuestoId, cantidadUsada, precioUnitarioVenta));
    }

    public boolean eliminar(int servicioId, int repuestoId) throws SQLException {
        return dao.eliminar(servicioId, repuestoId);
    }
}