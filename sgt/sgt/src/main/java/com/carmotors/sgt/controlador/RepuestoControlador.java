/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.controlador;

import com.carmotors.sgt.modelo.clases.Repuesto;
import com.carmotors.sgt.modelo.dao.RepuestoDAO;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Chavez
 */
public class RepuestoControlador {
    private final RepuestoDAO dao = new RepuestoDAO();
    
    public List<Repuesto> listar() throws SQLException{
        return dao.listar();
    }
    
    public Repuesto buscar(int id) throws SQLException{
        return dao.buscarPorId(id);
    }
    
    public boolean crear(String nombre, int repuestoTipoId, int proveedorId, double precioCompra, double precioVenta, int cantidadStock, int stockMinimo) throws SQLException {
        return dao.crear(new Repuesto(nombre, repuestoTipoId, proveedorId, precioCompra, precioVenta, cantidadStock, stockMinimo));
    }
    
    public boolean actualizar(int id, String nombre, int repuestoTipoId, int proveedorId, double precioCompra, double precioVenta, int cantidadStock, int stockMinimo) throws SQLException {
        return dao.actualizar(new Repuesto(id, nombre, repuestoTipoId, proveedorId, precioCompra, precioVenta, cantidadStock, stockMinimo));
    }
    
    public boolean eliminar(int id) throws SQLException {
        return dao.eliminar(id);
    }
    
    private void validarTexto(String s, String mensaje){
        if (s == null || s.isBlank()){
            throw new IllegalArgumentException(mensaje);
        }
    }
    
}
