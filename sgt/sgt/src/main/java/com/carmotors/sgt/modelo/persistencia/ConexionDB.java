/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.modelo.persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author Chavez
 */
public class ConexionDB {
    private static ConexionDB INSTANCIA = new ConexionDB();
    
    private static final String URL = "jdbc:mysql://localhost:3306/sgt";
    private static final String USER = "campus2023";
    private static final String PASS = "campus2023";

    private Connection conexion;
    
    private ConexionDB(){
    
    }

    public static ConexionDB getInstancia(){
        return INSTANCIA;
    }
    
    public Connection getConnection() throws SQLException{
        if (conexion == null || conexion.isClosed()){
            conexion = DriverManager.getConnection(URL, USER, PASS);
        }
        return conexion;
    }
}
