/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.nomina;

/**
 *
 * @author Usuario
 */

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class Nomina {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal miVentanaPrincipal = new VentanaPrincipal();
            miVentanaPrincipal.setVisible(true);
        });
    }
}

enum TipoCargo {
    DIRECTIVO, ESTRATEGICO, OPERATIVO
}

enum TipoGenero {
    MASCULINO, FEMENINO
}

class Empleado {

    private final String nombre;
    private final String apellidos;
    private final TipoCargo cargo;
    private final TipoGenero genero;
    private final double salarioDia;
    private final int diasTrabajados;
    private final double otrosIngresos;
    private final double pagosSalud;
    private final double aportePensiones;

    public Empleado(String nombre, String apellidos, TipoCargo cargo, TipoGenero genero,
            double salarioDia, int diasTrabajados, double otrosIngresos,
            double pagosSalud, double aportePensiones) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.cargo = cargo;
        this.genero = genero;
        this.salarioDia = salarioDia;
        this.diasTrabajados = diasTrabajados;
        this.otrosIngresos = otrosIngresos;
        this.pagosSalud = pagosSalud;
        this.aportePensiones = aportePensiones;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public TipoCargo getCargo() {
        return cargo;
    }

    public TipoGenero getGenero() {
        return genero;
    }

    public double getSalarioDia() {
        return salarioDia;
    }

    public int getDiasTrabajados() {
        return diasTrabajados;
    }

    public double getOtrosIngresos() {
        return otrosIngresos;
    }

    public double getPagosSalud() {
        return pagosSalud;
    }

    public double getAportePensiones() {
        return aportePensiones;
    }

    public double calcularNomina() {
        return (salarioDia * diasTrabajados) + otrosIngresos - pagosSalud - aportePensiones;
    }
}

class ListaEmpleados {

    private final List<Empleado> lista;

    public ListaEmpleados() {
        lista = new ArrayList<>();
    }

    public void agregarEmpleado(Empleado empleado) {
        lista.add(empleado);
    }

    public double calcularTotalNomina() {
        double totalNomina = 0;
        for (Empleado e : lista) {
            totalNomina += e.calcularNomina();
        }
        return totalNomina;
    }

    public String[][] obtenerMatriz() {
        String[][] datos = new String[lista.size()][3];
        for (int i = 0; i < lista.size(); i++) {
            Empleado e = lista.get(i);
            datos[i][0] = e.getNombre();
            datos[i][1] = e.getApellidos();
            datos[i][2] = String.format("%.2f", e.calcularNomina());
        }
        return datos;
    }

    public String convertirTexto() {
        StringBuilder sb = new StringBuilder();
        for (Empleado e : lista) {
            sb.append("Nombre = ").append(e.getNombre()).append("\n")
              .append("Apellidos = ").append(e.getApellidos()).append("\n")
              .append("Cargo = ").append(e.getCargo()).append("\n")
              .append("Género = ").append(e.getGenero()).append("\n")
              .append("Salario = $").append(e.getSalarioDia()).append("\n")
              .append("Días trabajados = ").append(e.getDiasTrabajados()).append("\n")
              .append("Otros ingresos = $").append(e.getOtrosIngresos()).append("\n")
              .append("Pagos salud = $").append(e.getPagosSalud()).append("\n")
              .append("Aportes pensiones = $").append(e.getAportePensiones()).append("\n")
              .append("---------\n");
        }
        sb.append("Total nómina = $").append(String.format("%.2f", calcularTotalNomina()));
        return sb.toString();
    }
}

class VentanaPrincipal extends JFrame implements ActionListener {

    private Container contenedor;
    private final ListaEmpleados empleados;
    private JMenuBar barraMenu;
    private JMenu menuOpciones;
    private JMenuItem itemMenu1;
    private JMenuItem itemMenu2;
    private JMenuItem itemMenu3;

    public VentanaPrincipal() {
        empleados = new ListaEmpleados();
        inicio();
        setTitle("Nómina");
        setSize(280, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        barraMenu = new JMenuBar();
        menuOpciones = new JMenu("Menú");
        itemMenu1 = new JMenuItem("Agregar empleado");
        itemMenu2 = new JMenuItem("Calcular nómina");
        itemMenu3 = new JMenuItem("Guardar archivo");

        menuOpciones.add(itemMenu1);
        menuOpciones.add(itemMenu2);
        menuOpciones.add(new javax.swing.JSeparator());
        menuOpciones.add(itemMenu3);

        barraMenu.add(menuOpciones);
        setJMenuBar(barraMenu);

        itemMenu1.addActionListener(this);
        itemMenu2.addActionListener(this);
        itemMenu3.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == itemMenu1) {
            VentanaAgregarEmpleado ventanaAgregar = new VentanaAgregarEmpleado(empleados);
            ventanaAgregar.setVisible(true);
        } else if (evento.getSource() == itemMenu2) {
            VentanaNomina ventanaNomina = new VentanaNomina(empleados);
            ventanaNomina.setVisible(true);
        } else if (evento.getSource() == itemMenu3) {
            JFileChooser fc = new JFileChooser();
            fc.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            int respuesta = fc.showOpenDialog(this);
            if (respuesta == JFileChooser.APPROVE_OPTION) {
                File directorioElegido = fc.getSelectedFile();
                String rutaDirectorio = directorioElegido.getAbsolutePath();
                try {
                    String contenido = empleados.convertirTexto();
                    File file = new File(rutaDirectorio + File.separator + "Nómina.txt");
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    FileWriter fw = new FileWriter(file);
                    BufferedWriter bw = new BufferedWriter(fw);
                    bw.write(contenido);
                    bw.close();

                    String mensaje = "El archivo de la nómina Nómina.txt se ha creado en " + rutaDirectorio;
                    JOptionPane.showMessageDialog(this, mensaje, "Mensaje", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Error al guardar el archivo: " + e.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
}

class VentanaAgregarEmpleado extends JFrame implements ActionListener {

    private Container contenedor;
    private final ListaEmpleados lista;

    private JLabel nombre, apellidos, cargo, salarioDia, numeroDias, genero, otrosIngresos, aportesSalud, pensiones;
    private JTextField campoNombre, campoApellidos, campoSalarioDia, campoOtrosIngresos, campoAportesSalud, campoPensiones;
    private ButtonGroup grupoGenero;
    private JRadioButton masculino, femenino;
    private JComboBox<String> campoCargo;
    private JSpinner campoNumeroDias;
    private SpinnerNumberModel modeloSpinner;
    private JButton agregar, limpiar;

    public VentanaAgregarEmpleado(ListaEmpleados lista) {
        this.lista = lista;
        inicio();
        setTitle("Agregar Empleado");
        setSize(310, 410);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        nombre = new JLabel("Nombre:");
        nombre.setBounds(20, 20, 135, 23);
        campoNombre = new JTextField();
        campoNombre.setBounds(160, 20, 115, 23);

        apellidos = new JLabel("Apellidos:");
        apellidos.setBounds(20, 50, 135, 23);
        campoApellidos = new JTextField();
        campoApellidos.setBounds(160, 50, 115, 23);

        cargo = new JLabel("Cargo:");
        cargo.setBounds(20, 80, 135, 23);
        campoCargo = new JComboBox<>();
        campoCargo.addItem("Directivo");
        campoCargo.addItem("Estratégico");
        campoCargo.addItem("Operativo");
        campoCargo.setBounds(160, 80, 115, 23);

        genero = new JLabel("Género:");
        genero.setBounds(20, 110, 135, 30);
        grupoGenero = new ButtonGroup();
        masculino = new JRadioButton("Masculino", true);
        masculino.setBounds(160, 110, 115, 25);
        femenino = new JRadioButton("Femenino");
        femenino.setBounds(160, 135, 115, 25);
        grupoGenero.add(masculino);
        grupoGenero.add(femenino);

        salarioDia = new JLabel("Salario por día:");
        salarioDia.setBounds(20, 170, 135, 23);
        campoSalarioDia = new JTextField();
        campoSalarioDia.setBounds(160, 170, 115, 23);

        numeroDias = new JLabel("Días trabajados al mes:");
        numeroDias.setBounds(20, 200, 140, 23);
        campoNumeroDias = new JSpinner();
        modeloSpinner = new SpinnerNumberModel(30, 1, 31, 1);
        campoNumeroDias.setModel(modeloSpinner);
        campoNumeroDias.setBounds(160, 200, 115, 23);

        otrosIngresos = new JLabel("Otros ingresos:");
        otrosIngresos.setBounds(20, 230, 135, 23);
        campoOtrosIngresos = new JTextField();
        campoOtrosIngresos.setBounds(160, 230, 115, 23);

        aportesSalud = new JLabel("Pagos por salud:");
        aportesSalud.setBounds(20, 260, 135, 23);
        campoAportesSalud = new JTextField();
        campoAportesSalud.setBounds(160, 260, 115, 23);

        pensiones = new JLabel("Aportes pensiones:");
        pensiones.setBounds(20, 290, 135, 23);
        campoPensiones = new JTextField();
        campoPensiones.setBounds(160, 290, 115, 23);

        agregar = new JButton("Agregar");
        agregar.setBounds(20, 325, 105, 25);
        agregar.addActionListener(this);

        limpiar = new JButton("Borrar");
        limpiar.setBounds(160, 325, 115, 25);
        limpiar.addActionListener(this);

        contenedor.add(nombre);
        contenedor.add(campoNombre);
        contenedor.add(apellidos);
        contenedor.add(campoApellidos);
        contenedor.add(cargo);
        contenedor.add(campoCargo);
        contenedor.add(genero);
        contenedor.add(masculino);
        contenedor.add(femenino);
        contenedor.add(salarioDia);
        contenedor.add(campoSalarioDia);
        contenedor.add(numeroDias);
        contenedor.add(campoNumeroDias);
        contenedor.add(otrosIngresos);
        contenedor.add(campoOtrosIngresos);
        contenedor.add(aportesSalud);
        contenedor.add(campoAportesSalud);
        contenedor.add(pensiones);
        contenedor.add(campoPensiones);
        contenedor.add(agregar);
        contenedor.add(limpiar);
    }

    private void limpiarCampos() {
        campoNombre.setText("");
        campoApellidos.setText("");
        campoSalarioDia.setText("");
        campoNumeroDias.setValue(30);
        campoOtrosIngresos.setText("");
        campoAportesSalud.setText("");
        campoPensiones.setText("");
    }

    private void añadirEmpleado() {
        String itemSeleccionado = (String) campoCargo.getSelectedItem();
        TipoCargo tipoC;
        if ("Directivo".equals(itemSeleccionado)) {
            tipoC = TipoCargo.DIRECTIVO;
        } else if ("Estratégico".equals(itemSeleccionado)) {
            tipoC = TipoCargo.ESTRATEGICO;
        } else {
            tipoC = TipoCargo.OPERATIVO;
        }

        TipoGenero tipoG = masculino.isSelected() ? TipoGenero.MASCULINO : TipoGenero.FEMENINO;

        try {
            String valor1 = campoNombre.getText().trim();
            String valor2 = campoApellidos.getText().trim();
            if (valor1.isEmpty() || valor2.isEmpty()) {
                throw new IllegalArgumentException("Nombre y apellidos son obligatorios.");
            }
            double valor3 = Double.parseDouble(campoSalarioDia.getText().trim());
            int valor4 = (Integer) campoNumeroDias.getValue();
            double valor5 = Double.parseDouble(campoOtrosIngresos.getText().trim());
            double valor6 = Double.parseDouble(campoAportesSalud.getText().trim());
            double valor7 = Double.parseDouble(campoPensiones.getText().trim());

            Empleado e = new Empleado(valor1, valor2, tipoC, tipoG, valor3, valor4, valor5, valor6, valor7);
            lista.agregarEmpleado(e);

            JOptionPane.showMessageDialog(this, "El empleado ha sido agregado",
                    "Mensaje", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Campo nulo o error en formato de número",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == agregar) {
            añadirEmpleado();
        } else if (evento.getSource() == limpiar) {
            limpiarCampos();
        }
    }
}

class VentanaNomina extends JFrame {

    private Container contenedor;
    private final ListaEmpleados lista;
    private JLabel empleados, nomina;
    private JTable tabla;

    public VentanaNomina(ListaEmpleados lista) {
        this.lista = lista;
        inicio();
        setTitle("Nómina de Empleados");
        setSize(370, 260);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        empleados = new JLabel("Lista de empleados:");
        empleados.setBounds(20, 10, 150, 23);

        String[][] datos = lista.obtenerMatriz();
        String[] titulos = {"NOMBRE", "APELLIDOS", "SUELDO"};

        DefaultTableModel model = new DefaultTableModel(datos, titulos);
        tabla = new JTable(model);
        JScrollPane scrollTabla = new JScrollPane(tabla);
        scrollTabla.setBounds(20, 40, 320, 120);

        nomina = new JLabel("Total nómina mensual = $" + String.format("%.2f", lista.calcularTotalNomina()));
        nomina.setBounds(20, 175, 300, 23);

        contenedor.add(empleados);
        contenedor.add(scrollTabla);
        contenedor.add(nomina);
    }
}