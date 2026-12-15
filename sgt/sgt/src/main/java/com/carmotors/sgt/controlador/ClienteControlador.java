/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.controlador;

import com.carmotors.sgt.modelo.clases.Cliente;
import com.carmotors.sgt.modelo.dao.ClienteDAO;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Chavez
 */
public class ClienteControlador {
    private final ClienteDAO dao = new ClienteDAO();
    
    public List<Cliente> listar() throws SQLException{
        return dao.listar();
    }
    
    public Cliente buscar(int id) throws SQLException{
        return dao.buscarPorId(id);
    }
    
    public boolean crear(String nombre, String documentoIdentidad, String telefono, String email) throws SQLException {
        return dao.crear(new Cliente(nombre, documentoIdentidad, telefono, email));
    }
    
    public boolean actualizar(int id, String nombre, String documentoIdentidad, String telefono, String email) throws SQLException {
        return dao.actualizar(new Cliente(id, nombre, documentoIdentidad, telefono, email));
    }
    
    public boolean eliminar(int id) throws SQLException {
        return dao.eliminar(id);
    }
    
}
