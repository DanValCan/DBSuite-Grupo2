# TESTS

## Controladores
### HabitacionController
1. [ ] listarHabitaciones()
2. [ ] agregarHabitacion()
3. [ ] buscarHabitacionPorId()
4. [ ] eliminarHabitacion()
5. [ ] filtrarHabitacionesPorCapacidad()
6. [ ] obtenerHabitacionesPorReserva()
7. [ ] estaHabitacionDisponible() (sin reserva que ignorar).
8. [ ] estaHabitacionDisponible() (excluyendo una reserva).
9. [ ] buscarHabitacionesDisponibles()
10. [ ] contarHabitacionesDisponibles()
11. [ ] filtrarHabitacionesPorTipo()
12. [ ] buscarHabitacionesDisponiblesPorTipo()

### ReservaController
1. [ ] listarReservas()
2. [ ] buscarReservaPorId()
3. [ ] calcularImporte()
4. [ ] validarFechas()
5. [ ] crearReserva()
6. [ ] cancelarReserva()
7. [ ] modificarReserva()
8. [ ] buscarReservasPorCliente()
9. [ ] buscarReservasPorHotel()
10. [ ] buscarReservasPorFechaEntrada()
11. [ ] buscarReservasPorFechaSalida()
12. [ ] buscarReservasPorEstado()

### ClienteController
1. [ ] agregarCliente()
2. [ ] listarClientes()
3. [ ] buscarClientePorId()
4. [ ] eliminarCliente()
5. [ ] modificarCliente()
6. [ ] buscarClientePorNombreApellido()

### HotelController
listarHoteles()
buscarHotelesPorCiudad()
agregarHotel()
buscarHotelPorId()

## DAO
### ClienteDAO
1. agregarCliente()
2. buscarPorId()
3. buscarClientePorNombreApellido()
4. listarClientes()
5. actualizarCliente()
6. eliminarCliente()

### HabitacionesDAO
1. agregarHabitacion()
2. obtenerListaHabitaciones()
3. obtenerHabitacionesHotel()
4. obtenerHabitacionPorId()
5. obtenerHabitacionesCapacidad()
6. filtrarHabitacionesPorTipo()
7. eliminarHabitacion()
8. buscarHabitacionesDisponibles()
9. buscarHabitacionesDisponiblesPorTipo()
10. obtenerHabitacionesPorReserva()
11. obtenerCapacidadListaHabitaciones()

### HotelesDAO
1. agregarHotel()
2. listarHoteles()
3. buscarHotelPorId()
4. getHotelesPorCiudad()
5. actualizarHotel()
6. eliminarHotel()

### ReservasDAO
1. agregarReserva()
2. habitacionOcupada()
3. getReservas()
4. buscarReservaPorId()
5. obtenerReservasPorCliente()
6. modificarReserva()
7. buscarReservasPorHotel()
8. buscarReservasPorFechaEntrada()
9. buscarReservasPorFechaSalida()
10. buscarReservasPorEstado()
11. cambiarEstadoReserva()

### Integracion
