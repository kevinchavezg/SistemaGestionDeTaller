/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.controlador;

import com.carmotors.sgt.modelo.clases.ServicioTecnico;
import com.carmotors.sgt.modelo.dao.ServicioTecnicoDAO;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Chavez
 */
public class ServicioTecnicoControlador {
    private final ServicioTecnicoDAO dao = new ServicioTecnicoDAO();

    public List<ServicioTecnico> listar() throws SQLException {
        return dao.listar();
    }

    public ServicioTecnico buscar(int servicioId, int tecnicoId) throws SQLException {
        return dao.buscarPorIds(servicioId, tecnicoId);
    }

    public boolean crear(int servicioId, int tecnicoId, double horasTrabajadas) throws SQLException {
        return dao.crear(new ServicioTecnico(servicioId, tecnicoId, horasTrabajadas));
    }

    public boolean actualizar(int servicioId, int tecnicoId, double horasTrabajadas) throws SQLException {
        return dao.actualizar(new ServicioTecnico(servicioId, tecnicoId, horasTrabajadas));
    }

    public boolean eliminar(int servicioId, int tecnicoId) throws SQLException {
        return dao.eliminar(servicioId, tecnicoId);
    }
}