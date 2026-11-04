# DBSuite - Sistema de Gestión Hotelera

DBSuite es una aplicación de consola en Java diseñada para la gestión integral de reservas, clientes y servicios de una cadena hotelera. El proyecto implementa una arquitectura **MVC (Modelo-Vista-Controlador)** con persistencia en **MySQL** mediante JDBC y patrones de diseño como **DAO** y **Factory**.

---

## 🛠️ Tecnologías y Requisitos

* **Lenguaje:** Java (JDK 17 o superior recomendado)
* **Base de Datos:** MySQL Server 8.0+
* **Conector:** MySQL Connector/J
* **IDE Recomendado:** IntelliJ IDEA, Eclipse o VS Code
* **Control de Versiones:** Git

---

## 📁 Estructura del Proyecto

```text
├── src/
│   └── dbsuite/         # Código fuente (Modelo, Vista, Controlador, DAO, Factores)
├── test/
│   └── dbsuite/         # Pruebas unitarias de controladores y componentes
├── .gitignore           # Exclusiones de Git (archivos .iml, .idea, etc.)
└── README.md            # Documentación principal del proyecto