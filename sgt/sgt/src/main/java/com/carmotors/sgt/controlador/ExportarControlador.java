/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.controlador;

import com.carmotors.sgt.modelo.clases.Exportar;
import com.carmotors.sgt.modelo.dao.ExportarOrdenDAO;
import java.sql.SQLException;

/**
 *
 * @author Chavez
 */
public class ExportarControlador {
    private final ExportarOrdenDAO dao = new ExportarOrdenDAO();
    
    public Exportar mostrar(int idS) throws SQLException{
        return dao.mostrar(idS);
    }
    
}
