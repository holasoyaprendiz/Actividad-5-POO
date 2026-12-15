/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hotel;

/**
 *
 * @author Usuario
 */




import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;

/**
 * Esta clase denominada Hotel define un hotel que contiene diez
 * habitaciones a ser ocupadas y liberadas por diferentes huespedes en
 * fechas determinadas.
 */
public class Hotel {
    public Vector<Habitacion> listaHabitaciones;

    public Hotel() {
        listaHabitaciones = new Vector<>();

        // Habitaciones 1 a 5: $120,000 por dia
        for (int i = 1; i <= 5; i++) {
            listaHabitaciones.add(new Habitacion(i, true, 120000));
        }

        // Habitaciones 6 a 10: $160,000 por dia
        for (int i = 6; i <= 10; i++) {
            listaHabitaciones.add(new Habitacion(i, true, 160000));
        }
    }

    /**
     * Dado un numero de habitacion, busca la fecha de ingreso del huesped.
     */
    public String buscarFechaIngresoHabitacion(int numero) {
        for (int i = 0; i < listaHabitaciones.size(); i++) {
            Habitacion habitacion = listaHabitaciones.elementAt(i);
            if (habitacion.getNumeroHabitacion() == numero) {
                if (habitacion.getHuesped() != null && habitacion.getHuesped().getFechaIngreso() != null) {
                    Date fecha = habitacion.getHuesped().getFechaIngreso();
                    DateFormat formatoFecha = new SimpleDateFormat("yyyy/MM/dd");
                    return formatoFecha.format(fecha);
                }
            }
        }
        return "";
    }

    /**
     * Devuelve true si la habitacion esta ocupada (!disponible).
     */
    public boolean buscarHabitacionOcupada(int numero) {
        for (int i = 0; i < listaHabitaciones.size(); i++) {
            Habitacion habitacion = listaHabitaciones.elementAt(i);
            if (habitacion.getNumeroHabitacion() == numero && !habitacion.getDisponible()) {
                return true;
            }
        }
        return false;
    }
}
