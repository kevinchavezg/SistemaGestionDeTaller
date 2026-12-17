/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.modelo.clases;
/**
 *
 * @author Chavez
 */
public class Exportar {
    private int idS;
    private String nombreC;
    private String placaV;
    private String marcaV;
    private String modeloV;
    private String descripcionS;
    
    
    public Exportar(){
        
    }

    public Exportar(int idS, String nombreC, String placaV, String marcaV, String modeloV, String descripcionS) {
        this.idS = idS;
        this.nombreC = nombreC;
        this.placaV = placaV;
        this.marcaV = marcaV;
        this.modeloV = modeloV;
        this.descripcionS = descripcionS;
    }

    public int getIdS() {
        return idS;
    }

    public void setIdS(int idS) {
        this.idS = idS;
    }

    public String getNombreC() {
        return nombreC;
    }

    public void setNombreC(String nombreC) {
        this.nombreC = nombreC;
    }

    public String getPlacaV() {
        return placaV;
    }

    public void setPlacaV(String placaV) {
        this.placaV = placaV;
    }

    public String getMarcaV() {
        return marcaV;
    }

    public void setMarcaV(String marcaV) {
        this.marcaV = marcaV;
    }

    public String getModeloV() {
        return modeloV;
    }

    public void setModeloV(String modeloV) {
        this.modeloV = modeloV;
    }

    public String getDescripcionS() {
        return descripcionS;
    }

    public void setDescripcionS(String descripcionS) {
        this.descripcionS = descripcionS;
    }
    
    
}


