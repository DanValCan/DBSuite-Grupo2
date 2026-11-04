# Tareas Pendientes - DBSuite - Producto 3

## Vistas - ojo los setters con ID
- [x] Menu Principal
- [x] Menu Clientes
- [x] Menu Habitaciones
- [x] Menu Hoteles
- [x] Menu Reservas

## Controladores
- [x] ClienteController
- [ ] HabitacionController
- [x] HotelController
- [ ] ReservaController

## Modelo -- getters y setters. OJO CON LOS ID
- [x] Cliente
- [x] Habitacion
- [ ] Hotel -- revisar si necesito el array habitaciones
- [ ] Reserva -- revisar si necesito el array habitaciones -- reservas definidas con CLIENTE no ID CLIENTE OJOOOO
metodos para crear sin id hechos

ojo reservas ya no tienen idHotel

## RESERVAS
Reservas contiene:
- idReserva
- fechEntrada
- fechaSalida
- numeroPersonas
- estadoReserva
- importeTotal
- idCliente (FK)

detalleReservas contiene:
- idReserva
- idHabitacion

habitacion contiene
- idHabitacion
- [...]
- idHotel