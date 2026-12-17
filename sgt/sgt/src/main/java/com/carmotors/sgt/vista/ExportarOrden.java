/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.vista;

import java.util.Scanner;
import com.carmotors.sgt.controlador.ExportarControlador;
import com.carmotors.sgt.modelo.clases.Exportar;
import com.carmotors.sgt.modelo.clases.ServiciosRepuestos;
import com.carmotors.sgt.controlador.ServiciosRepuestosControlador;
import java.sql.SQLException;

/**
 *
 * @author Chavez
 */
public class ExportarOrden {

    private static final Scanner sc = new Scanner(System.in);
    
    private static final ExportarControlador exportar = new ExportarControlador();
    private static final ServiciosRepuestosControlador servicioRepuestos = new ServiciosRepuestosControlador();

    public void mostrar() throws SQLException {
        System.out.println("\nExportar Orden de Servicio");
        System.out.print("Ingresar ID de orden: ");
        int id = sc.nextInt();
        sc.nextLine();
        exportar.mostrar(id);
        Exportar encontrado = exportar.mostrar(id);
        System.out.println("-----------------------------------------------------------------");
        System.out.println("ORDEN DE SERVICIO: No. " + encontrado.getIdS());
        System.out.println("-----------------------------------------------------------------");
        System.out.println("Taller: CarMotors");
        System.out.println("\n-- DATOS DEL CLIENTE --");
        System.out.println("Nombre: " + encontrado.getNombreC());
        System.out.println("\n-- DATOS DEL Vehiculo --");
        System.out.println("Placa: "  + encontrado.getPlacaV());
        System.out.println("Marca: "  + encontrado.getMarcaV());
        System.out.println("Modelo: "  + encontrado.getModeloV());
        System.out.println("-----------------------------------------------------------------");
        System.out.println("DETALLE DE LA REPARACION");
        System.out.println("-----------------------------------------------------------------");
        System.out.println("Descripción del Problema: \n"  + encontrado.getDescripcionS());
        System.out.println("-----------------------------------------------------------------");
        System.out.println("REPUESTOS UTILIZADOS");
        System.out.println("-----------------------------------------------------------------");
        ServiciosRepuestos sr2 = servicioRepuestos.buscars(id);
        System.out.println("Servicio: " + sr2.getServicioId() + " - Repuesto: " + sr2.getRepuestoId() + " - Cantidad: " + sr2.getCantidadUsada() + " - Precio Venta: " + sr2.getPrecioUnitarioVenta());
 
    sc.close();
    }
}
