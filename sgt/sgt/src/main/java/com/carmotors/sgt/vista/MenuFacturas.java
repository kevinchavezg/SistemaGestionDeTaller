/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.vista;

import java.util.Scanner;
import com.carmotors.sgt.controlador.FacturaControlador;
import com.carmotors.sgt.modelo.clases.Factura;
import java.sql.SQLException;
import java.util.List;
/**
 *
 * @author Chavez
 */
public class MenuFacturas {   
    private static final Scanner sc = new Scanner(System.in);
    private static final FacturaControlador factura = new FacturaControlador();
    
    public void mostrar() throws SQLException{
        int opcion = 0;

        while (opcion != 6) {
            System.out.println("\n===== Gestión de Facturas =====");
            System.out.println("1. Crear Factura");
            System.out.println("2. Listar Facturas");
            System.out.println("3. Buscar Factura");
            System.out.println("4. Actualizar Factura");
            System.out.println("5. Eliminar Factura");
            System.out.println("6. Regresar a Menu Principal");
            System.out.print("Opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();
        
            switch (opcion) {
                case 1:
                    System.out.println("\nCrear Factura");
                    System.out.print("Servicio ID: ");
                    int s = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Fecha emisión: ");
                    String f = sc.nextLine();
                    System.out.print("Total repuestos: ");
                    double tr = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Total mano de obra: ");
                    double tm = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("impuestos: ");
                    double im = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Total: ");
                    double t = sc.nextDouble();
                    sc.nextLine();
                    factura.crear(s, f, tr, tm, im, t);
                    System.out.println("\nFactura creada.");
                    break;
                case 2:
                    System.out.println("\nFacturas");
                    List<Factura> lista = factura.listar();
                    for (Factura factura : lista){
                        System.out.println(factura.getId() + " - " + factura.getServicioId() + " - " + factura.getFechaEmision() + " - " + factura.getTotalRepuestos()+ " - " + factura.getTotalMano() + " - " + factura.getImpuestos() + " - " + factura.getTotal());
                    }
                    break;
                case 3:
                    System.out.println("\nBuscar Factura");
                    System.out.print("ID: ");
                    int i = sc.nextInt();
                    sc.nextLine();
                    factura.buscar(i);
                    Factura encontrado = factura.buscar(i);
                    System.out.println(encontrado.getId() + " - " + encontrado.getId() + " - " + encontrado.getServicioId() + " - " + encontrado.getFechaEmision() + " - " + encontrado.getTotalRepuestos()+ " - " + encontrado.getTotalMano() + " - " + encontrado.getImpuestos() + " - " + encontrado.getTotal());
                    break;
                case 4:
                    System.out.println("\nActualizar Factura");
                    System.out.print("ID: ");
                    int i1 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Servicio ID: ");
                    int s1 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Fecha emisión: ");
                    String f1 = sc.nextLine();
                    System.out.print("Total repuestos: ");
                    double tr1 = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Total mano de obra: ");
                    double tm1 = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("impuestos: ");
                    double im1 = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Total: ");
                    double t1 = sc.nextDouble();
                    sc.nextLine();
                    factura.actualizar(i1, s1, f1, tr1, tm1, im1, t1);
                    System.out.println("\nCliente actualizado.");
                    break;
                case 5:
                    System.out.println("\nEliminar Factura");
                    System.out.print("ID: ");
                    int i2 = sc.nextInt();
                    sc.nextLine();
                    factura.eliminar(i2);
                    System.out.println("\nFactura eliminada.");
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
