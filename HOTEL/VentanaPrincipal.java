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
 * Ventana principal con barra de menu para consultar habitaciones
 * o registrar la salida de huespedes.
 */
public class VentanaPrincipal extends JFrame implements ActionListener {
    private Container contenedor;
    private JMenuBar barraMenu;
    private JMenu menuOpciones;
    private JMenuItem itemMenu1;
    private JMenuItem itemMenu2;
    private Hotel hotel;

    public VentanaPrincipal(Hotel hotel) {
        this.hotel = hotel;
        inicio();
        setTitle("Hotel");
        setSize(280, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());

        barraMenu = new JMenuBar();
        menuOpciones = new JMenu("Menú");
        itemMenu1 = new JMenuItem("Consultar habitaciones");
        itemMenu2 = new JMenuItem("Salida de huéspedes");

        menuOpciones.add(itemMenu1);
        menuOpciones.add(itemMenu2);
        barraMenu.add(menuOpciones);
        setJMenuBar(barraMenu);

        JLabel etiquetaBienvenida = new JLabel("Gestión de Hotel (10 habitaciones)", SwingConstants.CENTER);
        contenedor.add(etiquetaBienvenida, BorderLayout.CENTER);

        itemMenu1.addActionListener(this);
        itemMenu2.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == itemMenu1) {
            VentanaHabitaciones ventanaHabitaciones = new VentanaHabitaciones(hotel);
            ventanaHabitaciones.setVisible(true);
        } else if (evento.getSource() == itemMenu2) {
            try {
                String numeroHabitacion = JOptionPane.showInputDialog(
                        this,
                        "Ingrese número de habitación",
                        "Salida de huéspedes",
                        JOptionPane.QUESTION_MESSAGE
                );
                if (numeroHabitacion == null) {
                    return;
                }

                int numero = Integer.parseInt(numeroHabitacion.trim());
                if (numero < 1 || numero > 10) {
                    JOptionPane.showMessageDialog(
                            this,
                            "El número de habitación debe estar entre 1 y 10",
                            "Mensaje",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                } else if (hotel.buscarHabitacionOcupada(numero)) {
                    VentanaSalida ventanaSalida = new VentanaSalida(hotel, numero);
                    ventanaSalida.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(
                            this,
                            "La habitación ingresada no ha sido ocupada",
                            "Mensaje",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                        this,
                        "Campo nulo o error en formato de número",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
}
