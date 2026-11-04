-- Borramos la base entera cada vez ya que asi podemos reejecutar el script las veces que haga
-- falta sin que de error aunque esto se lleva por delante los datos y los procedimientos
DROP DATABASE IF EXISTS bdsuite;
CREATE DATABASE bdsuite;
USE bdsuite;

-- La clase Cliente pasa a ser la tabla cliente y el id lo genera MySQL solo con AUTO_INCREMENT ya
-- que asi no lo tiene que elegir el usuario y nunca se repite
CREATE TABLE cliente (
    idCliente INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    telefono VARCHAR(20),
    email VARCHAR(100),
    codigoPostal VARCHAR(10),
    tipoDocumento ENUM('DNI', 'PASAPORTE', 'NIE', 'OTROS') NOT NULL,
    numeroDocumento VARCHAR(20) NOT NULL UNIQUE
);

-- Va de las primeras del script ya que no apunta a ninguna otra tabla y en cambio habitacion y
-- reserva si que apuntan a ella asi que tiene que existir antes
CREATE TABLE hotel (
    idHotel INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    ciudad VARCHAR(100) NOT NULL,
    codigoPostal VARCHAR(10) NOT NULL
);

-- Metemos los tres tipos en una sola tabla con una columna tipo y todos los extras ya que es mas
-- simple de consultar aunque se queden columnas vacias en cada fila
CREATE TABLE habitacion (
    idHabitacion INT AUTO_INCREMENT PRIMARY KEY,
    numeroHabitacion INT NOT NULL,
    capacidad INT NOT NULL,
    precioPorNoche DECIMAL(10,2) NOT NULL,
    tipo ENUM('DobleTerraza', 'DobleVistaMar', 'Suite') NOT NULL,
    playaGrande BOOLEAN,
    playaPequena BOOLEAN,
    balcon BOOLEAN,
    terraza BOOLEAN,
    kingBed BOOLEAN,
    twinBed BOOLEAN,
    idHotel INT NOT NULL,
    UNIQUE (idHotel, numeroHabitacion),
    FOREIGN KEY (idHotel) REFERENCES hotel(idHotel)
);

-- Guardamos idHotel aunque se podria deducir por las habitaciones ya que la clase Reserva de Java
-- ya tiene ese campo y asi nos ahorramos una consulta al leerla
CREATE TABLE reserva (
    idReserva INT AUTO_INCREMENT PRIMARY KEY,
    idCliente INT NOT NULL,
    idHotel INT NOT NULL,
    fechaEntrada DATE NOT NULL,
    fechaSalida DATE NOT NULL,
    numeroPersonas INT NOT NULL,
    importeTotal DECIMAL(10,2) NOT NULL,
    estado ENUM('CONFIRMADA', 'CANCELADA', 'PENDIENTE') NOT NULL DEFAULT 'PENDIENTE',
    FOREIGN KEY (idCliente) REFERENCES cliente(idCliente),
    FOREIGN KEY (idHotel) REFERENCES hotel(idHotel)
);

-- La clave es la pareja entera y no un id nuevo ya que asi la propia tabla impide meter dos veces
-- la misma habitacion en la misma reserva
CREATE TABLE reserva_habitacion (
    idReserva INT NOT NULL,
    idHabitacion INT NOT NULL,
    PRIMARY KEY (idReserva, idHabitacion),
    FOREIGN KEY (idReserva) REFERENCES reserva(idReserva),
    FOREIGN KEY (idHabitacion) REFERENCES habitacion(idHabitacion)
);
