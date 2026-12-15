/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.controlador;

import com.carmotors.sgt.modelo.clases.Proveedor;
import com.carmotors.sgt.modelo.dao.ProveedorDAO;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Chavez
 */
public class ProveedorControlador {
    private final ProveedorDAO dao = new ProveedorDAO();
    
    public List<Proveedor> listar() throws SQLException{
        return dao.listar();
    }
    
    public Proveedor buscar(int id) throws SQLException{
        return dao.buscarPorId(id);
    }
    
    public boolean crear(String nombre, String contacto) throws SQLException {
        return dao.crear(new Proveedor(nombre, contacto));
    }
    
    public boolean actualizar(int id, String nombre, String contacto) throws SQLException {
        return dao.actualizar(new Proveedor(id, nombre, contacto));
    }
    
    public boolean eliminar(int id) throws SQLException {
        return dao.eliminar(id);
    }
    
}
