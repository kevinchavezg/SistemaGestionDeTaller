/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.vista;

import java.util.Scanner;
import com.carmotors.sgt.controlador.ProveedorControlador;
import com.carmotors.sgt.modelo.clases.Proveedor;
import java.sql.SQLException;
import java.util.List;
/**
 *
 * @author Chavez
 */
public class MenuProveedores {   
    private static final Scanner sc = new Scanner(System.in);
    private static final ProveedorControlador proveedor = new ProveedorControlador();
    
    public void mostrar() throws SQLException{
        int opcion = 0;

        while (opcion != 6) {
            System.out.println("\n===== Gestión de Proveedores =====");
            System.out.println("1. Crear Proveedor");
            System.out.println("2. Listar Proveedores");
            System.out.println("3. Buscar Proveedor");
            System.out.println("4. Actualizar Proveedor");
            System.out.println("5. Eliminar Proveedor");
            System.out.println("6. Regresar a Menu Principal");
            System.out.print("Opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();
        
            switch (opcion) {
                case 1:
                    System.out.println("\nCrear Proveedor");
                    System.out.print("Nombre: ");
                    String n = sc.nextLine();
                    System.out.print("Contacto: ");
                    String c = sc.nextLine();
                    proveedor.crear(n, c);
                    System.out.println("\nProveedor creado.");
                    break;
                case 2:
                    System.out.println("\nProveedores");
                    List<Proveedor> lista = proveedor.listar();
                    for (Proveedor proveedor : lista){
                        System.out.println(proveedor.getId() + " - " + proveedor.getNombre() + " - " + proveedor.getContacto());
                    }
                    break;
                case 3:
                    System.out.println("\nBuscar Proveedor");
                    System.out.print("ID: ");
                    int i = sc.nextInt();
                    sc.nextLine();
                    proveedor.buscar(i);
                    Proveedor encontrado = proveedor.buscar(i);
                    System.out.println(encontrado.getId() + " - " + encontrado.getNombre() + " - " + encontrado.getContacto());
                    break;
                case 4:
                    System.out.println("\nActualizar Proveedor");
                    System.out.print("ID: ");
                    int i1 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nombre: ");
                    String n1 = sc.nextLine();
                    System.out.print("Contacto: ");
                    String c1 = sc.nextLine();
                    proveedor.actualizar(i1, n1, c1);
                    System.out.println("\nProveedor actualizado.");
                    break;
                case 5:
                    System.out.println("\nEliminar Proveedor");
                    System.out.print("ID: ");
                    int i2 = sc.nextInt();
                    sc.nextLine();
                    proveedor.eliminar(i2);
                    System.out.println("\nProveedor eliminado.");
                    break;
                case 6:
                    System.out.println("Regresando a Menu Principal...");
                    Menu menuPrincipal = new Menu();
                    menuPrincipal.mostrar();
                    break;
                    
                default:
                    System.out.println("Opción Invalida.");
                
            }
        }
    sc.close();
    }
}
