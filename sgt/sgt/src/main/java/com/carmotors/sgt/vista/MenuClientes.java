/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.vista;

import java.util.Scanner;
import com.carmotors.sgt.controlador.ClienteControlador;
import com.carmotors.sgt.modelo.clases.Cliente;
import java.sql.SQLException;
import java.util.List;
/**
 *
 * @author Chavez
 */
public class MenuClientes {   
    private static final Scanner sc = new Scanner(System.in);
    private static final ClienteControlador cliente = new ClienteControlador();
    
    public void mostrar() throws SQLException{
        int opcion = 0;

        while (opcion != 6) {
            System.out.println("\n===== Gestión de Clientes =====");
            System.out.println("1. Crear Cliente");
            System.out.println("2. Listar Clientes");
            System.out.println("3. Buscar Cliente");
            System.out.println("4. Actualizar Cliente");
            System.out.println("5. Eliminar Cliente");
            System.out.println("6. Regresar a Menu Principal");
            System.out.print("Opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();
        
            switch (opcion) {
                case 1:
                    System.out.println("\nCrear Cliente");
                    System.out.print("Nombre: ");
                    String n = sc.nextLine();
                    System.out.print("Documento de identifiación: ");
                    String d = sc.nextLine();
                    System.out.print("Telefono: ");
                    String t = sc.nextLine();
                    System.out.print("Email: ");
                    String e = sc.nextLine();
                    cliente.crear(n, d, t, e);
                    System.out.println("\nCliente creado.");
                    break;
                case 2:
                    System.out.println("\nClientes");
                    List<Cliente> lista = cliente.listar();
                    for (Cliente cliente : lista){
                        System.out.println(cliente.getId() + " - " + cliente.getNombre() + " - " + cliente.getDocumentoIdentidad() + " - " + cliente.getTelefono() + " - " + cliente.getEmail());
                    }
                    break;
                case 3:
                    System.out.println("\nBuscar Cliente");
                    System.out.print("ID: ");
                    int i = sc.nextInt();
                    sc.nextLine();
                    cliente.buscar(i);
                    Cliente encontrado = cliente.buscar(i);
                    System.out.println(encontrado.getId() + " - " + encontrado.getNombre() + " - " + encontrado.getDocumentoIdentidad() + " - " + encontrado.getTelefono() + " - " + encontrado.getEmail());
                    break;
                case 4:
                    System.out.println("\nActualizar Cliente");
                    System.out.print("ID: ");
                    int i1 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nombre: ");
                    String n1 = sc.nextLine();
                    System.out.print("Documento de identifiación: ");
                    String d1 = sc.nextLine();
                    System.out.print("Telefono: ");
                    String t1 = sc.nextLine();
                    System.out.print("Email: ");
                    String e1 = sc.nextLine();
                    cliente.actualizar(i1, n1, d1, t1, e1);
                    System.out.println("\nCliente actualizado.");
                    break;
                case 5:
                    System.out.println("\nEliminar Cliente");
                    System.out.print("ID: ");
                    int i2 = sc.nextInt();
                    sc.nextLine();
                    cliente.eliminar(i2);
                    System.out.println("\nCliente eliminado.");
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
