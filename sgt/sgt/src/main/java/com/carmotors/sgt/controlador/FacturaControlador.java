/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.controlador;

import com.carmotors.sgt.modelo.clases.Factura;
import com.carmotors.sgt.modelo.dao.FacturaDAO;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Chavez
 */
public class FacturaControlador {
    private final FacturaDAO dao = new FacturaDAO();
    
    public List<Factura> listar() throws SQLException{
        return dao.listar();
    }
    
    public Factura buscar(int id) throws SQLException{
        return dao.buscarPorId(id);
    }
    
    public boolean crear(int servicioId, String fechaEmision, double totalRepuestos, double totalMano, double impuestos, double total) throws SQLException {
        return dao.crear(new Factura(servicioId, fechaEmision, totalRepuestos, totalMano, impuestos, total));
    }
    
    public boolean actualizar(int id, int servicioId, String fechaEmision, double totalRepuestos, double totalMano, double impuestos, double total) throws SQLException {
        return dao.actualizar(new Factura(id, servicioId, fechaEmision, totalRepuestos, totalMano, impuestos, total));
    }
    
    public boolean eliminar(int id) throws SQLException {
        return dao.eliminar(id);
    }
    
}
