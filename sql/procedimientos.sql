USE bdsuite;

DROP PROCEDURE IF EXISTS sp_insertar_cliente;
DROP PROCEDURE IF EXISTS sp_actualizar_cliente;
DROP PROCEDURE IF EXISTS sp_eliminar_cliente;
DROP PROCEDURE IF EXISTS sp_insertar_hotel;
DROP PROCEDURE IF EXISTS sp_insertar_habitacion;
DROP PROCEDURE IF EXISTS sp_eliminar_habitacion;
DROP PROCEDURE IF EXISTS sp_insertar_reserva;
DROP PROCEDURE IF EXISTS sp_actualizar_reserva;
DROP PROCEDURE IF EXISTS sp_cambiar_estado_reserva;
DROP PROCEDURE IF EXISTS sp_agregar_habitacion_reserva;
DROP PROCEDURE IF EXISTS sp_eliminar_habitaciones_reserva;

-- Cambiamos el separador a $$ ya que los procedimientos llevan punto y coma dentro y si no MySQL
-- cortaria el procedimiento por la mitad
DELIMITER $$

-- El parametro OUT nos devuelve el id que acaba de generar MySQL ya que Java no lo sabe hasta que
-- el INSERT se ha ejecutado
CREATE PROCEDURE sp_insertar_cliente(
    IN p_nombre VARCHAR(50),
    IN p_apellido VARCHAR(100),
    IN p_telefono VARCHAR(20),
    IN p_email VARCHAR(100),
    IN p_codigoPostal VARCHAR(10),
    IN p_tipoDocumento VARCHAR(20),
    IN p_numeroDocumento VARCHAR(20),
    OUT p_idCliente INT
)
BEGIN
    INSERT INTO cliente (nombre, apellido, telefono, email, codigoPostal, tipoDocumento, numeroDocumento)
    VALUES (p_nombre, p_apellido, p_telefono, p_email, p_codigoPostal, p_tipoDocumento, p_numeroDocumento);

    SET p_idCliente = LAST_INSERT_ID();
END$$

-- Contamos las filas antes de actualizar ya que un UPDATE que no cambia nada tampoco da error y
-- asi Java puede saber si el cliente existia
CREATE PROCEDURE sp_actualizar_cliente(
    IN p_idCliente INT,
    IN p_nombre VARCHAR(50),
    IN p_apellido VARCHAR(100),
    IN p_telefono VARCHAR(20),
    IN p_email VARCHAR(100),
    IN p_codigoPostal VARCHAR(10),
    IN p_tipoDocumento VARCHAR(20),
    IN p_numeroDocumento VARCHAR(20),
    OUT p_filas INT
)
BEGIN
    SELECT COUNT(*) INTO p_filas FROM cliente WHERE idCliente = p_idCliente;

    IF p_filas > 0 THEN
        UPDATE cliente
        SET nombre = p_nombre,
            apellido = p_apellido,
            telefono = p_telefono,
            email = p_email,
            codigoPostal = p_codigoPostal,
            tipoDocumento = p_tipoDocumento,
            numeroDocumento = p_numeroDocumento
        WHERE idCliente = p_idCliente;
    END IF;
END$$

-- Mismo patron que actualizar porque un DELETE sin coincidencias tampoco falla y necesitamos saber
-- si habia algo que borrar
CREATE PROCEDURE sp_eliminar_cliente(
    IN p_idCliente INT,
    OUT p_filas INT
)
BEGIN
    SELECT COUNT(*) INTO p_filas FROM cliente WHERE idCliente = p_idCliente;

    IF p_filas > 0 THEN
        DELETE FROM cliente WHERE idCliente = p_idCliente;
    END IF;
END$$

CREATE PROCEDURE sp_insertar_hotel(
    IN p_nombre VARCHAR(100),
    IN p_ciudad VARCHAR(100),
    IN p_codigoPostal VARCHAR(10),
    OUT p_idHotel INT
)
BEGIN
    INSERT INTO hotel (nombre, ciudad, codigoPostal)
    VALUES (p_nombre, p_ciudad, p_codigoPostal);

    SET p_idHotel = LAST_INSERT_ID();
END$$

-- Recibe los seis extras aunque cada tipo solo use dos ya que los que no aplican se quedan a NULL
-- y asi distinguimos entre un no y un no procede
CREATE PROCEDURE sp_insertar_habitacion(
    IN p_numeroHabitacion INT,
    IN p_capacidad INT,
    IN p_precioPorNoche DECIMAL(10,2),
    IN p_tipo VARCHAR(20),
    IN p_playaGrande BOOLEAN,
    IN p_playaPequena BOOLEAN,
    IN p_balcon BOOLEAN,
    IN p_terraza BOOLEAN,
    IN p_kingBed BOOLEAN,
    IN p_twinBed BOOLEAN,
    IN p_idHotel INT,
    OUT p_idHabitacion INT
)
BEGIN
    INSERT INTO habitacion (numeroHabitacion, capacidad, precioPorNoche, tipo,
                            playaGrande, playaPequena, balcon, terraza, kingBed, twinBed, idHotel)
    VALUES (p_numeroHabitacion, p_capacidad, p_precioPorNoche, p_tipo,
            p_playaGrande, p_playaPequena, p_balcon, p_terraza, p_kingBed, p_twinBed, p_idHotel);

    SET p_idHabitacion = LAST_INSERT_ID();
END$$

CREATE PROCEDURE sp_eliminar_habitacion(
    IN p_idHabitacion INT,
    OUT p_filas INT
)
BEGIN
    SELECT COUNT(*) INTO p_filas FROM habitacion WHERE idHabitacion = p_idHabitacion;

    IF p_filas > 0 THEN
        DELETE FROM habitacion WHERE idHabitacion = p_idHabitacion;
    END IF;
END$$

-- Solo graba la reserva ya que las habitaciones las mete el DAO despues una a una comprobando
-- antes que esten libres
CREATE PROCEDURE sp_insertar_reserva(
    IN p_idCliente INT,
    IN p_idHotel INT,
    IN p_fechaEntrada DATE,
    IN p_fechaSalida DATE,
    IN p_numeroPersonas INT,
    IN p_importeTotal DECIMAL(10,2),
    IN p_estado VARCHAR(20),
    OUT p_idReserva INT
)
BEGIN
    INSERT INTO reserva (idCliente, idHotel, fechaEntrada, fechaSalida,
                         numeroPersonas, importeTotal, estado)
    VALUES (p_idCliente, p_idHotel, p_fechaEntrada, p_fechaSalida,
            p_numeroPersonas, p_importeTotal, p_estado);

    SET p_idReserva = LAST_INSERT_ID();
END$$

CREATE PROCEDURE sp_actualizar_reserva(
    IN p_idReserva INT,
    IN p_idCliente INT,
    IN p_idHotel INT,
    IN p_fechaEntrada DATE,
    IN p_fechaSalida DATE,
    IN p_numeroPersonas INT,
    IN p_importeTotal DECIMAL(10,2),
    IN p_estado VARCHAR(20),
    OUT p_filas INT
)
BEGIN
    SELECT COUNT(*) INTO p_filas FROM reserva WHERE idReserva = p_idReserva;

    IF p_filas > 0 THEN
        UPDATE reserva
        SET idCliente = p_idCliente,
            idHotel = p_idHotel,
            fechaEntrada = p_fechaEntrada,
            fechaSalida = p_fechaSalida,
            numeroPersonas = p_numeroPersonas,
            importeTotal = p_importeTotal,
            estado = p_estado
        WHERE idReserva = p_idReserva;
    END IF;
END$$

CREATE PROCEDURE sp_cambiar_estado_reserva(
    IN p_idReserva INT,
    IN p_estado VARCHAR(20),
    OUT p_filas INT
)
BEGIN
    SELECT COUNT(*) INTO p_filas FROM reserva WHERE idReserva = p_idReserva;

    IF p_filas > 0 THEN
        UPDATE reserva SET estado = p_estado WHERE idReserva = p_idReserva;
    END IF;
END$$

-- Comprobamos el solapamiento de fechas aqui ya que una tabla no puede impedir que dos reservas
-- pidan la misma habitacion las mismas noches
CREATE PROCEDURE sp_agregar_habitacion_reserva(
    IN p_idReserva INT,
    IN p_idHabitacion INT
)
BEGIN
    DECLARE v_entrada DATE;
    DECLARE v_salida DATE;
    DECLARE v_estado VARCHAR(20);

    SELECT fechaEntrada, fechaSalida, estado
    INTO v_entrada, v_salida, v_estado
    FROM reserva
    WHERE idReserva = p_idReserva;

    IF v_estado <> 'CANCELADA' THEN
        IF EXISTS (
            SELECT 1
            FROM reserva_habitacion rh
            JOIN reserva r ON r.idReserva = rh.idReserva
            WHERE rh.idHabitacion = p_idHabitacion
              AND r.idReserva <> p_idReserva
              AND r.estado <> 'CANCELADA'
              AND r.fechaEntrada < v_salida
              AND r.fechaSalida > v_entrada
        ) THEN
            SIGNAL SQLSTATE '45000'
                SET MESSAGE_TEXT = 'La habitacion no esta disponible en esas fechas';
        END IF;
    END IF;

    INSERT INTO reserva_habitacion (idReserva, idHabitacion)
    VALUES (p_idReserva, p_idHabitacion);
END$$

CREATE PROCEDURE sp_eliminar_habitaciones_reserva(
    IN p_idReserva INT
)
BEGIN
    DELETE FROM reserva_habitacion WHERE idReserva = p_idReserva;
END$$

DELIMITER ;
