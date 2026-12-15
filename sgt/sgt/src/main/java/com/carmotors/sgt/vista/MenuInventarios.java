/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.vista;

import java.util.Scanner;
import com.carmotors.sgt.controlador.RepuestoControlador;
import com.carmotors.sgt.modelo.clases.Repuesto;
import java.sql.SQLException;
import java.util.List;
/**
 *
 * @author Chavez
 */
public class MenuInventarios {   
    private static final Scanner sc = new Scanner(System.in);
    private static final RepuestoControlador repuesto = new RepuestoControlador();
    
    public void mostrar() throws SQLException{
        int opcion = 0;

        while (opcion != 6) {
            System.out.println("\n===== Gestión de Inventarios =====");
            System.out.println("1. Crear Repuesto");
            System.out.println("2. Listar Repuestos");
            System.out.println("3. Buscar Repuesto");
            System.out.println("4. Actualizar Repuesto");
            System.out.println("5. Eliminar Repuesto");
            System.out.println("6. Regresar a Menu Principal");
            System.out.print("Opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();
        
            switch (opcion) {
                case 1:
                    System.out.println("\nCrear Repuesto");
                    System.out.print("Nombre: ");
                    String n = sc.nextLine();
                    System.out.print("Tipo repuesto ID: ");
                    int t = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Proveedor ID: ");
                    int p = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Precio compra: ");
                    double pc = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Precio venta: ");
                    double pv = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("cantidad stock: ");
                    int c = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Stock minimo: ");
                    int s = sc.nextInt();
                    sc.nextLine();
                    repuesto.crear(n, t, p, pc, pv, c, s);
                    System.out.println("\nRepuesto creado.");
                    break;
                case 2:
                    System.out.println("\nRepuestos");
                    List<Repuesto> lista = repuesto.listar();
                    for (Repuesto repuesto : lista){
                        System.out.println(repuesto.getId() + " - " + repuesto.getNombre() + " - " + repuesto.getProveedorId() + " - " + repuesto.getPrecioCompra() + " - " + repuesto.getPrecioVenta() + " - " + repuesto.getCantidadStock());
                    }
                    break;
                case 3:
                    System.out.println("\nBuscar Repuesto");
                    System.out.print("ID: ");
                    int i = sc.nextInt();
                    sc.nextLine();
                    repuesto.buscar(i);
                    Repuesto encontrado = repuesto.buscar(i);
                    System.out.println(encontrado.getId() + " - " + encontrado.getNombre() + " - " + encontrado.getProveedorId() + " - " + encontrado.getPrecioCompra() + " - " + encontrado.getPrecioVenta() + " - " + encontrado.getCantidadStock());
                    break;
                case 4:
                    System.out.println("\nActualizar Repuesto");
                    System.out.print("ID: ");
                    int i1 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nombre: ");
                    String n1 = sc.nextLine();
                    System.out.print("Tipo repuesto ID: ");
                    int t1 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Proveedor ID: ");
                    int p1 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Precio compra: ");
                    double pc1 = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Precio venta: ");
                    double pv1 = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("cantidad stock: ");
                    int c1 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Stock minimo: ");
                    int s1 = sc.nextInt();
                    sc.nextLine();
                    repuesto.actualizar(i1, n1, t1, p1, pc1, pv1, c1, s1);
                    System.out.println("\nRepuesto actualizado.");
                    break;
                case 5:
                    System.out.println("\nEliminar Repuesto");
                    System.out.print("ID: ");
                    int i2 = sc.nextInt();
                    sc.nextLine();
                    repuesto.eliminar(i2);
                    System.out.println("\nRepuesto eliminado.");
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
