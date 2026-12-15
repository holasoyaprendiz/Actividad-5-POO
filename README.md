# Actividad 5

Proyecto de **Programación Orientada a Objetos (POO)** desarrollado en **Java (AWT / Swing)** en **Apache NetBeans** para gestionar el ingreso y salida de huéspedes en un hotel de 10 habitaciones simples.

## Información académica
- **Universidad:** Universidad Nacional de Colombia — Sede Medellín
- **Facultad:** Facultad de Minas / Facultad de Ciencias de la Computación y Decisión
- **Programa:** Ingeniería de Sistemas e Informática
- **Profesor:** Walter Hugo Arboleda Mazo
- **Estudiante:** Samuel Zapata García

## Reglas del negocio
- **Habitaciones 1 a 5:** tarifa de **$120.000** por día.
- **Habitaciones 6 a 10:** tarifa de **$160.000** por día.
- **Consulta e ingreso:** permite ver las 10 habitaciones y su estado (`Disponible` / `No disponible`), seleccionar una habitación disponible mediante `JSpinner`, validar datos obligatorios y fecha (`aaaa-mm-dd`) y registrar el huésped marcando la habitación como no disponible.
- **Salida:** solicita el número de habitación, verifica que esté ocupada, valida que la fecha de salida sea posterior a la de ingreso, calcula los días de alojamiento y el total a pagar, y libera la habitación al registrar la salida.

## Estructura del paquete `com.mycompany.hotel`
- `Principal.java`: punto de entrada (`main`) que inicializa `Hotel` y muestra `VentanaPrincipal`.
- `Hotel.java`: crea las 10 habitaciones y provee métodos de consulta de disponibilidad y fecha de ingreso.
- `Habitacion.java`: modela número, disponibilidad, precio por día y huésped asignado.
- `Huesped.java`: almacena nombres, apellidos, documento de identidad, fechas de ingreso/salida y cálculo de días de alojamiento.
- `VentanaPrincipal.java`: ventana principal con barra de menú (`Consultar habitaciones` y `Salida de huéspedes`).
- `VentanaHabitaciones.java`: interfaz para consultar el estado de las habitaciones y elegir una para reservar.
- `VentanaIngreso.java`: formulario con `GridBagLayout` para registrar los datos del huésped y su fecha de ingreso.
- `VentanaSalida.java`: formulario con `GridBagLayout` para calcular días y total a pagar y registrar la salida.
