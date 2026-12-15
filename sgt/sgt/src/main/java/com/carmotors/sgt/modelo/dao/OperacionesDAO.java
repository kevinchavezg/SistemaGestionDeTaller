/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.modelo.dao;

import com.carmotors.sgt.modelo.persistencia.ConexionDB;
import java.sql.Connection;
import java.sql.SQLException;

/**
 *
 * @author Chavez
 */
public abstract class OperacionesDAO {
    protected Connection obtenerConexion() throws SQLException{
        return ConexionDB.getInstancia().getConnection();
    }
}
