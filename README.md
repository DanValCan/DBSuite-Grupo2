# DBSuite - Sistema de Gestión Hotelera

DBSuite es una aplicación de consola desarrollada en Java para la gestión integral de reservas, clientes, habitaciones y
servicios de una cadena hotelera.

El proyecto implementa una arquitectura **MVC (Modelo-Vista-Controlador)**, con persistencia de datos en **MySQL**
mediante JDBC y patrones de diseño como **DAO (Data Access Object)** y **Factory**, favoreciendo la separación de
responsabilidades, la modularidad y el mantenimiento del código.

---

Prerequisito: configurar ConexionEjemplo, y cambiar el nombre a Conexion.

---

## ✨ Funcionalidades

La aplicación permite gestionar los principales elementos de un sistema hotelero:

- **Gestión de habitaciones:** registro, consulta y administración de habitaciones.
- **Gestión de clientes:** creación, búsqueda y consulta de clientes.
- **Gestión de reservas:** creación, consulta, modificación y cancelación de reservas.
- **Gestión de servicios:** administración de los servicios disponibles en el hotel.
- **Consulta de disponibilidad:** búsqueda de habitaciones disponibles en función de las fechas.
- **Persistencia de datos:** almacenamiento y recuperación de información mediante una base de datos MySQL.

---

## 🛠️ Tecnologías utilizadas

| Tecnología    | Utilización                                |
|---------------|--------------------------------------------|
| Java          | Lenguaje de programación principal         |
| MySQL         | Sistema gestor de bases de datos           |
| JDBC          | Conexión y comunicación entre Java y MySQL |
| IntelliJ IDEA | Entorno de desarrollo                      |
| Git           | Control de versiones                       |
| GitHub        | Repositorio y colaboración                 |

---

## 🏗️ Arquitectura y patrones de diseño

El proyecto sigue una arquitectura **MVC (Modelo-Vista-Controlador)**, que permite separar las responsabilidades de la
aplicación y organizar el código en diferentes capas.

### Arquitectura MVC

- **Modelo (Model):** contiene las entidades y clases que representan los elementos del dominio, como clientes,
  habitaciones y reservas.
- **Vista (View):** proporciona la interfaz de usuario mediante consola, mostrando información y recogiendo las entradas
  del usuario.
- **Controlador (Controller):** gestiona las operaciones de la aplicación, recibe las acciones de la vista y coordina
  las operaciones sobre el modelo.

### Patrones de diseño

Además, se utilizan los siguientes patrones:

- **DAO (Data Access Object):** encapsula las operaciones de acceso a la base de datos, separando la lógica de
  persistencia del resto de la aplicación. Se utilizan interfaces e implementaciones concretas para definir las
  operaciones de cada entidad.
- **Factory:** centraliza la creación de los objetos DAO y proporciona las implementaciones correspondientes, reduciendo
  el acoplamiento entre los controladores y las clases de acceso a datos.

### Acceso a datos

La comunicación con MySQL se realiza mediante **JDBC**, utilizando conexiones y sentencias preparadas
(`PreparedStatement`) para ejecutar las operaciones SQL.

---

## 🙋 Autores

- [Daniel Valin Cano](https://github.com/DanValCan)
- [Carlota Losada Hernandez](https://github.com/carlotalosada)
- [Oriol González García](https://github.com/shiny-droid)
- [Alvaro García Álvarez](https://github.com/agarciaalvarez8-gif)
- [Manuel Luis Fernández Delgado](https://github.com/macfer79)

---

## 📁 Estructura del proyecto

C:.
|   .gitignore
|   producto1FP447_DBSuite.iml
|   README.md
|   
+---.idea
|   .... 
|            
+---out
|   .... 
|                           
+---resources
|   \---META-INF
|           persistence.xml
|           
+---src
|   \---dbsuite
|       +---controlador
|       |       ClienteController.java
|       |       Controlador.java
|       |       HabitacionController.java
|       |       HotelController.java
|       |       ReservaController.java
|       |       
|       +---modelo
|       |   |   Cliente.java
|       |   |   Datos.java
|       |   |   DobleTerraza.java
|       |   |   DobleVistaMar.java
|       |   |   EstadoReserva.java
|       |   |   FechaReservaInvalidaException.java
|       |   |   Habitacion.java
|       |   |   HabitacionNoDisponibleException.java
|       |   |   Hotel.java
|       |   |   Reserva.java
|       |   |   ReservaNoEncontradaException.java
|       |   |   Suite.java
|       |   |   TipoDocumento.java
|       |   |   
|       |   \---dao
|       |       |   DAOFactory.java
|       |       |   
|       |       +---implementaciones
|       |       |       ClientesDAO.java
|       |       |       HabitacionesDAO.java
|       |       |       HotelesDAO.java
|       |       |       ReservasDAO.java
|       |       |       
|       |       \---interfaces
|       |               IClientesDAO.java
|       |               IHabitacionesDAO.java
|       |               IHotelesDAO.java
|       |               IReservasDAO.java
|       |               
|       +---utilidad
|       |       Conexion.java
|       |       ConexionEjemplo.java
|       |       JPAUtil.java
|       |       
|       \---vista
|               Entrada.java
|               Main.java
|               MenuClientes.java
|               MenuHabitaciones.java
|               MenuHoteles.java
|               MenuReservas.java
|               Vista.java
|               
\---test
    \---dbsuite
        \---controlador
                ClienteControllerTest.java
                HabitacionControllerTest.java
                HotelControllerTest.java
                ReservaControllerTest.java
