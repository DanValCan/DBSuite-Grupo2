USE bdsuite;

-- Datos de ejemplo para no tener que teclearlos a mano cada vez que rehacemos la base de datos
-- desde cero
INSERT INTO hotel (nombre, ciudad, codigoPostal) VALUES
    ('Hotel Sol', 'Barcelona', '08001'),
    ('Hotel Luna', 'Malaga', '29001');

INSERT INTO cliente (nombre, apellido, telefono, email, codigoPostal, tipoDocumento, numeroDocumento) VALUES
    ('Ana', 'Lopez', '600111222', 'ana@correo.com', '08001', 'DNI', '12345678A'),
    ('John', 'Smith', '600333444', 'john@correo.com', '10001', 'PASAPORTE', 'X1234567');

INSERT INTO habitacion (numeroHabitacion, capacidad, precioPorNoche, tipo,
                        playaGrande, playaPequena, balcon, terraza, kingBed, twinBed, idHotel) VALUES
    (101, 2, 90.00, 'DobleTerraza', NULL, NULL, TRUE, TRUE, NULL, NULL, 1),
    (102, 2, 120.00, 'DobleVistaMar', TRUE, FALSE, NULL, NULL, NULL, NULL, 1),
    (201, 4, 220.00, 'Suite', NULL, NULL, NULL, NULL, TRUE, FALSE, 1),
    (101, 2, 80.00, 'DobleTerraza', NULL, NULL, FALSE, TRUE, NULL, NULL, 2);
