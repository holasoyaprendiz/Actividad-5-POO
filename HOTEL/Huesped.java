/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hotel;

/**
 *
 * @author Usuario
 */



import java.util.Date;
import java.util.concurrent.TimeUnit;

/**
 * Esta clase denominada Huésped define un huésped del hotel que
 * ocupará una determinada habitación por ciertos días.
 */
public class Huesped {
    private String nombres;
    private String apellidos;
    private int documentoIdentidad;
    private Date fechaIngreso;
    private Date fechaSalida;

    public Huesped(String nombres, String apellidos, int documentoIdentidad) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.documentoIdentidad = documentoIdentidad;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public int getDocumentoIdentidad() {
        return documentoIdentidad;
    }

    public void setDocumentoIdentidad(int documentoIdentidad) {
        this.documentoIdentidad = documentoIdentidad;
    }

    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public Date getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(Date fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    /**
     * Calcula la cantidad de días de alojamiento entre fechaIngreso y fechaSalida.
     */
    public int obtenerDiasAlojamiento() {
        if (fechaIngreso == null || fechaSalida == null) {
            return 0;
        }
        long diferenciaMs = fechaSalida.getTime() - fechaIngreso.getTime();
        long dias = TimeUnit.MILLISECONDS.toDays(diferenciaMs);
        return (int) Math.max(1, dias);
    }
}
