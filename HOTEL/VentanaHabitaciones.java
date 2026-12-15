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
import javax.swing.*;

/**
 * Muestra las 10 habitaciones y su disponibilidad, permitiendo seleccionar
 * una habitacion disponible para registrar el ingreso de un huesped.
 */
public class VentanaHabitaciones extends JFrame implements ActionListener {
    private Container contenedor;
    private JLabel[] etiquetasHabitacion = new JLabel[10];
    private JLabel[] etiquetasDisponibilidad = new JLabel[10];
    private JLabel habitacionSeleccionada;
    private JSpinner campoHabitacionSeleccionada;
    private SpinnerNumberModel modeloSpinner;
    private JButton botonAceptar;
    private Hotel hotel;

    public VentanaHabitaciones(Hotel hotel) {
        this.hotel = hotel;
        inicio();
        setTitle("Habitaciones");
        setSize(760, 260);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        int[] posX = {20, 160, 300, 440, 580};

        for (int i = 0; i < 10; i++) {
            int col = i % 5;
            int fila = i / 5;
            int x = posX[col];
            int yLabel = (fila == 0) ? 30 : 120;
            int yEstado = (fila == 0) ? 50 : 140;

            etiquetasHabitacion[i] = new JLabel("Habitación " + (i + 1));
            etiquetasHabitacion[i].setBounds(x, yLabel, 135, 23);

            Habitacion hab = hotel.listaHabitaciones.elementAt(i);
            String estadoTexto = hab.getDisponible() ? "Disponible" : "No disponible";
            etiquetasDisponibilidad[i] = new JLabel(estadoTexto);
            etiquetasDisponibilidad[i].setBounds(x, yEstado, 110, 23);

            contenedor.add(etiquetasHabitacion[i]);
            contenedor.add(etiquetasDisponibilidad[i]);
        }

        habitacionSeleccionada = new JLabel("Habitación a reservar:");
        habitacionSeleccionada.setBounds(250, 180, 145, 23);

        modeloSpinner = new SpinnerNumberModel(1, 1, 10, 1);
        campoHabitacionSeleccionada = new JSpinner(modeloSpinner);
        campoHabitacionSeleccionada.setBounds(400, 180, 50, 23);

        botonAceptar = new JButton("Aceptar");
        botonAceptar.setBounds(470, 180, 100, 23);
        botonAceptar.addActionListener(this);

        contenedor.add(habitacionSeleccionada);
        contenedor.add(campoHabitacionSeleccionada);
        contenedor.add(botonAceptar);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == botonAceptar) {
            int habitacion = (int) campoHabitacionSeleccionada.getValue();
            if (!hotel.buscarHabitacionOcupada(habitacion)) {
                VentanaIngreso ventanaIngreso = new VentanaIngreso(hotel, habitacion);
                dispose();
                ventanaIngreso.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "La habitación está ocupada",
                        "Mensaje",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        }
    }
}
