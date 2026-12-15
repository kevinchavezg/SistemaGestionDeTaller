# Sistema de Gestión para el Taller Automotriz CarMotors

## 1. Descripción del Contexto
El **Sistema de Gestión para el Taller Automotriz CarMotors** es una aplicación de consola desarrollada en Java que centraliza la operación diaria del taller: registro de clientes y vehículos, gestión de órdenes de servicio, asignación de técnicos y repuestos, control de inventario y proveedores, pedidos de compra y emisión de facturas.

El sistema busca reemplazar el control disperso o manual por un flujo estructurado que mantenga trazabilidad entre las órdenes de servicio, los recursos utilizados y la facturación, reduciendo errores de registro y facilitando el seguimiento de la información en MySQL.

## 2. Tecnologías Utilizadas
* **Lenguaje:** Java 17
* **IDE:** Apache NetBeans 18
* **Gestor de compilación / dependencias:** Maven 
* **Base de datos:** MySQL
* **Acceso a datos:** JDBC (`Connection`, `PreparedStatement`, `ResultSet`)
* **Control de versiones:** Git

## 3. Funcionalidades Implementadas
El sistema se organiza en módulos accesibles desde el menú principal:

* **Gestión de Clientes y Vehículos:** Alta, consulta, búsqueda, actualización y baja de clientes y de los vehículos asociados a cada uno.
* **Gestión de Servicios (Órdenes de Servicio):** Creación, listado, búsqueda, actualización y eliminación de órdenes de servicio vinculadas a vehículos, tipos de mantenimiento y estados del servicio.
* **Repuestos y Técnicos por Servicio:** Asociación, consulta, actualización de cantidades/horas y desvinculación de repuestos (`servicios_repuestos`) y técnicos (`servicios_tecnicos`) dentro de una orden de servicio.
* **Inventario y Proveedores:** Administración de proveedores, tipos de repuestos, catálogo de repuestos (precios, stock actual y stock mínimo), órdenes de compra (`pedidos_compra`) y su detalle (`pedidos_compra_detalle`).
* **Facturación:** Registro y consulta de facturas asociadas a los servicios realizados (mano de obra, repuestos, impuestos y total final).

### Reglas de Negocio Principales
* **Integridad referencial:** No se pueden registrar vehículos, órdenes de servicio, pedidos de compra ni asignaciones sin referencias válidas a las entidades padre correspondientes en la base de datos.
* **Claves compuestas en tablas de detalle/relación:** Tablas como `servicios_repuestos`, `servicios_tecnicos` y `pedidos_compra_detalle` identifican cada registro por la combinación de sus dos llaves foráneas (por ejemplo, `servicio_id` y `repuesto_id`), evitando duplicar el mismo ítem dentro del mismo servicio o pedido.


## 4. Modelo de la Base de Datos
La base de datos `sgt` está modelada de forma relacional en MySQL para conectar el ciclo de atención al cliente con el abastecimiento de repuestos y la facturación:

* **Clientes y Vehículos:** Un cliente puede tener uno o más vehículos (`clientes` → `vehiculos`).
* **Servicios y Catálogos:** Cada servicio (`servicios`) se asocia a un vehículo, un tipo de mantenimiento (`mantenimiento_tipos`) y un estado (`servicio_estados`).
* **Relaciones de Servicio:** `servicios_repuestos` vincula `servicios` con `repuestos` (registrando cantidad usada y precio unitario de venta); `servicios_tecnicos` vincula `servicios` con `tecnicos` (registrando horas trabajadas).
* **Abastecimiento:** `proveedores` provee `repuestos` (clasificados por `repuesto_tipos`) y recibe `pedidos_compra`, cuyo desglose se guarda en `pedidos_compra_detalle`.
* **Facturación:** `facturas` consolida los montos de repuestos, mano de obra, impuestos y total final para un `servicio_id`.

![Diagrama Entidad-Relación CarMotors](docs/ERUML.png)


---

## 2. Instrucciones de Instalación y Ejecución

### Requisitos Previos
* **JDK 17** instalado y configurado en las variables de entorno (`JAVA_HOME`).
* **Apache Maven** instalado *(si usas proyecto Maven)* y **Apache NetBeans 18** (opcional).
* **MySQL Server** en ejecución y **Git** instalado.

### Clonación
```bash
git clone https://github.com/kevinchavezg/SistemaGestionDeTaller.git
cd SistemaGestionDeTaller
````
### Autor
#### Kevin Chávez
