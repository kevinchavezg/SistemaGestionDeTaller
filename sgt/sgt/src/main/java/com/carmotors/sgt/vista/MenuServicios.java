/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.carmotors.sgt.vista;

import java.util.Scanner;
import com.carmotors.sgt.controlador.ServicioControlador;
import com.carmotors.sgt.controlador.VehiculoControlador;
import com.carmotors.sgt.controlador.ServicioTecnicoControlador;
import com.carmotors.sgt.controlador.ServiciosRepuestosControlador;
import com.carmotors.sgt.modelo.clases.Servicio;
import com.carmotors.sgt.modelo.clases.Vehiculo;
import com.carmotors.sgt.modelo.clases.ServicioTecnico;
import com.carmotors.sgt.modelo.clases.ServiciosRepuestos;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Chavez
 */
public class MenuServicios {

    private static final Scanner sc = new Scanner(System.in);
    private static final ServicioControlador servicio = new ServicioControlador();
    private static final VehiculoControlador vehiculo = new VehiculoControlador();
    private static final ServiciosRepuestosControlador servicioRepuestos = new ServiciosRepuestosControlador();
    private static final ServicioTecnicoControlador servicioTecnico = new ServicioTecnicoControlador();

    public void mostrar() throws SQLException {
        int opcion = 0;

        while (opcion != 21) {
            System.out.println("\n===== Gestión de Servicios =====");
            System.out.println("--- Ordenes de Servicio ---");
            System.out.println("1. Crear Orden de Servicio");
            System.out.println("2. Listar Ordenes de Servicio");
            System.out.println("3. Buscar Orden de Servicio");
            System.out.println("4. Actualizar Orden de Servicio");
            System.out.println("5. Eliminar Orden de Servicio");
            System.out.println("--- Vehiculos ---");
            System.out.println("6. Crear Vehiculo");
            System.out.println("7. Listar Vehiculos");
            System.out.println("8. Buscar Vehiculo");
            System.out.println("9. Actualizar Vehiculo");
            System.out.println("10. Eliminar Vehiculo");
            System.out.println("--- Repuestos en Servicio ---");
            System.out.println("11. Asignar Repuesto a Servicio");
            System.out.println("12. Listar Repuestos de Servicios");
            System.out.println("13. Buscar Repuesto en Servicio");
            System.out.println("14. Actualizar Repuesto en Servicio");
            System.out.println("15. Quitar Repuesto de Servicio");
            System.out.println("--- Tecnicos en Servicio ---");
            System.out.println("16. Asignar Tecnico a Servicio");
            System.out.println("17. Listar Tecnicos de Servicios");
            System.out.println("18. Buscar Tecnico en Servicio");
            System.out.println("19. Actualizar Horas de Tecnico en Servicio");
            System.out.println("20. Quitar Tecnico de Servicio");
            System.out.println("21. Regresar a Menu Principal");
            System.out.print("Opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("\nCrear Orden de Servicio");
                    System.out.print("Vehiculo ID: ");
                    int v = sc.nextInt();
                    sc.nextLine();
                    System.out.print("ID tipo mantenimiento: ");
                    int t = sc.nextInt();
                    sc.nextLine();
                    System.out.print("fecha recepción: ");
                    String fr = sc.nextLine();
                    System.out.print("fecha entrega: ");
                    String fe = sc.nextLine();
                    System.out.print("Descripcion del problema: ");
                    String d = sc.nextLine();
                    System.out.print("Costo mano de obra: ");
                    double c = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Estado ID: ");
                    int e = sc.nextInt();
                    sc.nextLine();
                    servicio.crear(v, t, fr, fe, d, c, e);
                    System.out.println("\nOrden de servicio creada.");
                    break;
                case 2:
                    System.out.println("\nOrdenes de Servicio");
                    List<Servicio> lista = servicio.listar();
                    for (Servicio servicio : lista) {
                        System.out.println(servicio.getId() + " - " + servicio.getVehiculoId() + " - " + servicio.getMantenimientoTipoId() + " - " + servicio.getFechaRecepcion() + " - " + servicio.getFechaEntrega() + " - " + servicio.getDescripcionProblema() + " - " + servicio.getCostoMano() + " - " + servicio.getEstadoId());
                    }
                    break;
                case 3:
                    System.out.println("\nBuscar Orden de Servicio");
                    System.out.print("ID: ");
                    int i = sc.nextInt();
                    sc.nextLine();
                    servicio.buscar(i);
                    Servicio encontrado = servicio.buscar(i);
                    System.out.println(encontrado.getId() + " - " + encontrado.getVehiculoId() + " - " + encontrado.getMantenimientoTipoId() + " - " + encontrado.getFechaRecepcion() + " - " + encontrado.getFechaEntrega() + " - " + encontrado.getDescripcionProblema() + " - " + encontrado.getCostoMano() + " - " + encontrado.getEstadoId());
                    break;
                case 4:
                    System.out.println("\nActualizar Orden de Servicio");
                    System.out.print("ID: ");
                    int i1 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Vehiculo ID: ");
                    int v1 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("ID tipo mantenimiento: ");
                    int t1 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("fecha recepción: ");
                    String fr1 = sc.nextLine();
                    System.out.print("fecha entrega: ");
                    String fe1 = sc.nextLine();
                    System.out.print("Descripcion del problema: ");
                    String d1 = sc.nextLine();
                    System.out.print("Costo mano de obra: ");
                    double c1 = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Estado ID: ");
                    int e1 = sc.nextInt();
                    sc.nextLine();
                    servicio.actualizar(i1, v1, t1, fr1, fe1, d1, c1, e1);
                    System.out.println("\nOrden de Servicio actualizada.");
                    break;
                case 5:
                    System.out.println("\nEliminar Orden de Servicio");
                    System.out.print("ID: ");
                    int i2 = sc.nextInt();
                    sc.nextLine();
                    servicio.eliminar(i2);
                    System.out.println("\nOrden de Servicio eliminada.");
                    break;
                case 6:
                    System.out.println("\nCrear Vehiculo");
                    System.out.print("Cliente ID: ");
                    int vc = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Placa: ");
                    String vp = sc.nextLine();
                    System.out.print("Marca: ");
                    String vm = sc.nextLine();
                    System.out.print("Modelo: ");
                    String vmo = sc.nextLine();
                    vehiculo.crear(vc, vp, vm, vmo);
                    System.out.println("\nVehiculo creado.");
                    break;
                case 7:
                    System.out.println("\nVehiculos");
                    List<Vehiculo> listav = vehiculo.listar();
                    for (Vehiculo vehiculo : listav) {
                        System.out.println(vehiculo.getId() + " - " + vehiculo.getClienteId() + " - " + vehiculo.getPlaca() + " - " + vehiculo.getMarca() + " - " + vehiculo.getModelo());
                    }
                    break;
                case 8:
                    System.out.println("\nBuscar Vehiculo");
                    System.out.print("ID: ");
                    int iv = sc.nextInt();
                    sc.nextLine();
                    vehiculo.buscar(iv);
                    Vehiculo encontradov = vehiculo.buscar(iv);
                    System.out.println(encontradov.getId() + " - " + encontradov.getClienteId() + " - " + encontradov.getPlaca() + " - " + encontradov.getMarca() + " - " + encontradov.getModelo());
                    break;
                case 9:
                    System.out.println("\nActualizar Vehiculo");
                    System.out.print("ID: ");
                    int iv1 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Cliente ID: ");
                    int vc1 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Placa: ");
                    String vp1 = sc.nextLine();
                    System.out.print("Marca: ");
                    String vm1 = sc.nextLine();
                    System.out.print("Modelo: ");
                    String vmo1 = sc.nextLine();
                    vehiculo.actualizar(iv1, vc1, vp1, vm1, vmo1);
                    System.out.println("\nVehiculo actualizado.");
                    break;
                case 10:
                    System.out.println("\nEliminar Vehiculo");
                    System.out.print("ID: ");
                    int iv2 = sc.nextInt();
                    sc.nextLine();
                    vehiculo.eliminar(iv2);
                    System.out.println("\nVehiculo eliminado.");
                    break;
                case 11:
                    System.out.println("\nAsignar Repuesto a Servicio");
                    System.out.print("Servicio ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Repuesto ID: ");
                    int rid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Cantidad usada: ");
                    int cant = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Precio unitario venta: ");
                    double precio = sc.nextDouble();
                    sc.nextLine();
                    servicioRepuestos.crear(sid, rid, cant, precio);
                    System.out.println("\nRepuesto asignado al servicio.");
                    break;
                case 12:
                    System.out.println("\nRepuestos en Servicios");
                    List<ServiciosRepuestos> listas = servicioRepuestos.listar();
                    for (ServiciosRepuestos sr : listas) {
                        System.out.println("Servicio: " + sr.getServicioId() + " - Repuesto: " + sr.getRepuestoId() + " - Cantidad: " + sr.getCantidadUsada() + " - Precio Venta: " + sr.getPrecioUnitarioVenta());
                    }
                    break;
                case 13:
                    System.out.println("\nBuscar Repuesto en Servicio");
                    System.out.print("Servicio ID: ");
                    int sid2 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Repuesto ID: ");
                    int rid2 = sc.nextInt();
                    sc.nextLine();
                    ServiciosRepuestos sr2 = servicioRepuestos.buscar(sid2, rid2);
                    if (sr2 != null) {
                        System.out.println("Servicio: " + sr2.getServicioId() + " - Repuesto: " + sr2.getRepuestoId() + " - Cantidad: " + sr2.getCantidadUsada() + " - Precio Venta: " + sr2.getPrecioUnitarioVenta());
                    } else {
                        System.out.println("Registro de repuesto en servicio no encontrado.");
                    }
                    break;
                case 14:
                    System.out.println("\nActualizar Repuesto en Servicio");
                    System.out.print("Servicio ID: ");
                    int sid3 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Repuesto ID: ");
                    int rid3 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nueva cantidad usada: ");
                    int cant3 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nuevo precio unitario venta: ");
                    double precio3 = sc.nextDouble();
                    sc.nextLine();
                    servicioRepuestos.actualizar(sid3, rid3, cant3, precio3);
                    System.out.println("\nRepuesto en servicio actualizado.");
                    break;
                case 15:
                    System.out.println("\nQuitar Repuesto de Servicio");
                    System.out.print("Servicio ID: ");
                    int sid4 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Repuesto ID: ");
                    int rid4 = sc.nextInt();
                    sc.nextLine();
                    servicioRepuestos.eliminar(sid4, rid4);
                    System.out.println("\nRepuesto eliminado del servicio.");
                    break;
                case 16:
                    System.out.println("\nAsignar Tecnico a Servicio");
                    System.out.print("Servicio ID: ");
                    int sid5 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Tecnico ID: ");
                    int tid5 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Horas trabajadas: ");
                    double horas5 = sc.nextDouble();
                    sc.nextLine();
                    servicioTecnico.crear(sid5, tid5, horas5);
                    System.out.println("\nTecnico asignado al servicio.");
                    break;
                case 17:
                    System.out.println("\nTecnicos en Servicios");
                    List<ServicioTecnico> listat = servicioTecnico.listar();
                    for (ServicioTecnico st : listat) {
                        System.out.println("Servicio: " + st.getServicioId() + " - Tecnico: " + st.getTecnicoId() + " - Horas: " + st.getHorasTrabajadas());
                    }
                    break;
                case 18:
                    System.out.println("\nBuscar Tecnico en Servicio");
                    System.out.print("Servicio ID: ");
                    int sid6 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Tecnico ID: ");
                    int tid6 = sc.nextInt();
                    sc.nextLine();
                    ServicioTecnico st = servicioTecnico.buscar(sid6, tid6);
                    if (st != null) {
                        System.out.println("Servicio: " + st.getServicioId() + " - Tecnico: " + st.getTecnicoId() + " - Horas: " + st.getHorasTrabajadas());
                    } else {
                        System.out.println("Asignacion de tecnico no encontrada.");
                    }
                    break;
                case 19:
                    System.out.println("\nActualizar Horas de Tecnico en Servicio");
                    System.out.print("Servicio ID: ");
                    int sid7 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Tecnico ID: ");
                    int tid7 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nuevas horas trabajadas: ");
                    double horas7 = sc.nextDouble();
                    sc.nextLine();
                    servicioTecnico.actualizar(sid7, tid7, horas7);
                    System.out.println("\nHoras actualizadas.");
                    break;
                case 20:
                    System.out.println("\nQuitar Tecnico de Servicio");
                    System.out.print("Servicio ID: ");
                    int sid8 = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Tecnico ID: ");
                    int tid8 = sc.nextInt();
                    sc.nextLine();
                    servicioTecnico.eliminar(sid8, tid8);
                    System.out.println("\nTecnico quitado del servicio.");
                    break;
                case 21:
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
