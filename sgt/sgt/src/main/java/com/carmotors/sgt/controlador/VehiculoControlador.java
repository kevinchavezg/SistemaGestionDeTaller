/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.controlador;

import com.carmotors.sgt.modelo.clases.Vehiculo;
import com.carmotors.sgt.modelo.dao.VehiculoDAO;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Chavez
 */
public class VehiculoControlador {
    private final VehiculoDAO dao = new VehiculoDAO();
    
    public List<Vehiculo> listar() throws SQLException{
        return dao.listar();
    }
    
    public Vehiculo buscar(int id) throws SQLException{
        return dao.buscarPorId(id);
    }
    
    public boolean crear(int clienteId, String placa, String marca, String modelo) throws SQLException {
        return dao.crear(new Vehiculo(clienteId, placa, marca, modelo));
    }
    
    public boolean actualizar(int id, int clienteId, String placa, String marca, String modelo) throws SQLException {
        return dao.actualizar(new Vehiculo(id, clienteId, placa, marca, modelo));
    }
    
    public boolean eliminar(int id) throws SQLException {
        return dao.eliminar(id);
    }
    
}
