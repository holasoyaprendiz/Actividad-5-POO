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
 * Ventana para registrar los datos del huesped y fecha de ingreso
 * en una habitacion previamente seleccionada.
 */
public class VentanaIngreso extends JFrame implements ActionListener {
    private Container contenedor;
    private JLabel habitacion;
    private JButton aceptar, cancelar;
    private JLabel nombre, apellidos, documentoIdentidad;
    private JLabel huesped;
    private JTextField campoNombre, campoApellidos, campoDocumentoIdentidad;
    private JLabel fechaIngreso;
    private JTextField campoFechaIngreso;
    private int numeroHabitacionReservada;
    private Hotel hotel;

    public VentanaIngreso(Hotel hotel, int numeroHabitacionReservada) {
        this.hotel = hotel;
        this.numeroHabitacionReservada = numeroHabitacionReservada;
        inicio();
        setTitle("Ingreso");
        setSize(320, 260);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(4, 4, 4, 4);

        habitacion = new JLabel("Habitación: " + numeroHabitacionReservada);
        c.gridx = 0;
        c.gridy = 0;
        contenedor.add(habitacion, c);

        fechaIngreso = new JLabel("Fecha (aaaa-mm-dd):");
        c.gridx = 0;
        c.gridy = 1;
        contenedor.add(fechaIngreso, c);

        campoFechaIngreso = new JTextField(12);
        c.gridx = 1;
        c.gridy = 1;
        contenedor.add(campoFechaIngreso, c);

        huesped = new JLabel("Huésped");
        c.gridx = 0;
        c.gridy = 2;
        contenedor.add(huesped, c);

        nombre = new JLabel("Nombre:");
        c.gridx = 0;
        c.gridy = 3;
        contenedor.add(nombre, c);

        campoNombre = new JTextField(12);
        c.gridx = 1;
        c.gridy = 3;
        contenedor.add(campoNombre, c);

        apellidos = new JLabel("Apellidos:");
        c.gridx = 0;
        c.gridy = 4;
        contenedor.add(apellidos, c);

        campoApellidos = new JTextField(12);
        c.gridx = 1;
        c.gridy = 4;
        contenedor.add(campoApellidos, c);

        documentoIdentidad = new JLabel("Doc. Identidad:");
        c.gridx = 0;
        c.gridy = 5;
        contenedor.add(documentoIdentidad, c);

        campoDocumentoIdentidad = new JTextField(12);
        c.gridx = 1;
        c.gridy = 5;
        contenedor.add(campoDocumentoIdentidad, c);

        aceptar = new JButton("Aceptar");
        c.gridx = 0;
        c.gridy = 6;
        contenedor.add(aceptar, c);
        aceptar.addActionListener(this);

        cancelar = new JButton("Cancelar");
        c.gridx = 1;
        c.gridy = 6;
        contenedor.add(cancelar, c);
        cancelar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == aceptar) {
            String nombreTxt = campoNombre.getText().trim();
            String apellidosTxt = campoApellidos.getText().trim();
            String docTxt = campoDocumentoIdentidad.getText().trim();
            String fechaIngresada = campoFechaIngreso.getText().trim();

            if (nombreTxt.isEmpty() || apellidosTxt.isEmpty() || docTxt.isEmpty() || fechaIngresada.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Todos los campos son obligatorios",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            try {
                int doc = Integer.parseInt(docTxt);
                SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyy-MM-dd");
                formatoFecha.setLenient(false);
                Date fecha = formatoFecha.parse(fechaIngresada);

                for (int i = 0; i < hotel.listaHabitaciones.size(); i++) {
                    Habitacion hab = hotel.listaHabitaciones.elementAt(i);
                    if (hab.getNumeroHabitacion() == this.numeroHabitacionReservada) {
                        Huesped nuevoHuesped = new Huesped(nombreTxt, apellidosTxt, doc);
                        nuevoHuesped.setFechaIngreso(fecha);
                        hab.setHuesped(nuevoHuesped);
                        hab.setDisponible(false);
                        hotel.listaHabitaciones.set(i, hab);

                        JOptionPane.showMessageDialog(
                                this,
                                "El huésped ha sido registrado",
                                "Mensaje",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                        dispose();
                        break;
                    }
                }
            } catch (ParseException e) {
                JOptionPane.showMessageDialog(
                        this,
                        "La fecha no está en el formato solicitado (aaaa-mm-dd)",
                        "Mensaje",
                        JOptionPane.ERROR_MESSAGE
                );
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                        this,
                        "El documento de identidad debe ser un número válido",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        } else if (evento.getSource() == cancelar) {
            dispose();
        }
    }
}
