/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hotel;

/**
 *
 * @author Usuario
 */




import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;

/**
 * Ventana para calcular dias de alojamiento, total a pagar y registrar
 * la salida de un huesped liberando la habitacion.
 */
public class VentanaSalida extends JFrame implements ActionListener {
    private Container contenedor;
    private JLabel habitacion;
    private JLabel fechaIngreso, fechaSalida, cantidadDias;
    private JTextField campoFechaSalida;
    private JLabel totalPago;
    private JButton calcular, registrarSalida;
    private Hotel hotel;
    private int numeroHabitacion;
    private int posicionHabitacion = -1;
    private Habitacion habitacionOcupada;

    public VentanaSalida(Hotel hotel, int numero) {
        this.hotel = hotel;
        this.numeroHabitacion = numero;
        inicio();
        setTitle("Salida huéspedes");
        setSize(300, 270);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(4, 4, 4, 4);

        habitacion = new JLabel("Habitación: " + numeroHabitacion);
        c.gridx = 0;
        c.gridy = 0;
        contenedor.add(habitacion, c);

        String fecha = hotel.buscarFechaIngresoHabitacion(numeroHabitacion);
        fechaIngreso = new JLabel("Fecha de ingreso: " + fecha);
        c.gridx = 0;
        c.gridy = 1;
        contenedor.add(fechaIngreso, c);

        fechaSalida = new JLabel("Fecha de salida (aaaa-mm-dd):");
        c.gridx = 0;
        c.gridy = 2;
        contenedor.add(fechaSalida, c);

        campoFechaSalida = new JTextField(12);
        c.gridx = 0;
        c.gridy = 3;
        contenedor.add(campoFechaSalida, c);

        calcular = new JButton("Calcular");
        c.gridx = 0;
        c.gridy = 4;
        contenedor.add(calcular, c);
        calcular.addActionListener(this);

        cantidadDias = new JLabel("Cantidad de días: ");
        c.gridx = 0;
        c.gridy = 5;
        contenedor.add(cantidadDias, c);

        totalPago = new JLabel("Total: $");
        c.gridx = 0;
        c.gridy = 6;
        contenedor.add(totalPago, c);

        registrarSalida = new JButton("RegistrarSalida");
        c.gridx = 0;
        c.gridy = 7;
        registrarSalida.setEnabled(false);
        contenedor.add(registrarSalida, c);
        registrarSalida.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == calcular) {
            String fechaS = campoFechaSalida.getText().trim();
            if (fechaS.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Debe ingresar una fecha de salida",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            try {
                SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyy-MM-dd");
                formatoFecha.setLenient(false);
                Date fecha2 = formatoFecha.parse(fechaS);

                for (int i = 0; i < hotel.listaHabitaciones.size(); i++) {
                    Habitacion hab = hotel.listaHabitaciones.elementAt(i);
                    if (hab.getNumeroHabitacion() == this.numeroHabitacion && hab.getHuesped() != null) {
                        posicionHabitacion = i;
                        habitacionOcupada = hab;

                        Date fecha1 = hab.getHuesped().getFechaIngreso();
                        if (fecha1.compareTo(fecha2) < 0) {
                            hab.getHuesped().setFechaSalida(fecha2);
                            int cantidad = hab.getHuesped().obtenerDiasAlojamiento();
                            cantidadDias.setText("Cantidad de días: " + cantidad);

                            double valor = cantidad * hab.getPrecioDia();
                            totalPago.setText("Total: $" + valor);
                            registrarSalida.setEnabled(true);
                        } else {
                            registrarSalida.setEnabled(false);
                            JOptionPane.showMessageDialog(
                                    this,
                                    "La fecha de salida debe ser mayor que la de ingreso",
                                    "Mensaje",
                                    JOptionPane.ERROR_MESSAGE
                            );
                        }
                        break;
                    }
                }
            } catch (ParseException e) {
                registrarSalida.setEnabled(false);
                JOptionPane.showMessageDialog(
                        this,
                        "La fecha no está en el formato solicitado (aaaa-mm-dd)",
                        "Mensaje",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        } else if (evento.getSource() == registrarSalida && habitacionOcupada != null && posicionHabitacion >= 0) {
            habitacionOcupada.setHuesped(null);
            habitacionOcupada.setDisponible(true);
            hotel.listaHabitaciones.set(posicionHabitacion, habitacionOcupada);

            JOptionPane.showMessageDialog(
                    this,
                    "Se ha registrado la salida del huésped",
                    "Mensaje",
                    JOptionPane.INFORMATION_MESSAGE
            );
            dispose();
        }
    }
}
