/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.vista;


import java.util.Scanner;
import java.sql.SQLException;
/**
 *
 * @author Chavez
 */
public class Menu {
    Scanner sc = new Scanner(System.in);
    
    public void mostrar() throws SQLException {
        int opcion = 0;

        while (opcion != 7) {
            System.out.println("\n===== CarMotors SGT =====");
            System.out.println("1. Gestión de Inventarios");
            System.out.println("2. Gestión de Servicios");
            System.out.println("3. Gestión de Clientes");
            System.out.println("4. Gestión de Proveedores");
            System.out.println("5. Gestión de Facturación");
            System.out.println("6. Exportar Orden de Servicio");
            System.out.println("7. Salir");
            System.out.print("Opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();
        
            switch (opcion) {
                case 1:
                    MenuInventarios menuInventario = new MenuInventarios();
                    menuInventario.mostrar();
                    break;
                case 2:
                    MenuServicios menuServicio = new MenuServicios();
                    menuServicio.mostrar();
                    break;
                case 3:
                    MenuClientes menuCliente = new MenuClientes();
                    menuCliente.mostrar();
                    break;
                case 4:
                    MenuProveedores menuProveedor = new MenuProveedores();
                    menuProveedor.mostrar();
                    break;
                case 5:
                    MenuFacturas menuFactura = new MenuFacturas();
                    menuFactura.mostrar();
                    break;
                case 6:
                    ExportarOrden exportarOrden = new ExportarOrden();
                    exportarOrden.mostrar();
                    break;
                case 7:
                    System.out.println("Cerrando SGT...");
                    break;
                    
                default:
                    System.out.println("Opción Invalida.");
            }
        }
    sc.close();
    } 
}
