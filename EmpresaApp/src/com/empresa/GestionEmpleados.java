package com.empresa;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class GestionEmpleados extends JFrame {
    private JTextArea areaTexto;
    private ArrayList<Empleado> empleados;

    public GestionEmpleados() {
        setTitle("Gestión de Empresa");
        setSize(500, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        empleados = new ArrayList<>();

        
        JPanel panelBotones = new JPanel(new GridLayout(1, 3, 10, 10));

        JButton btnDesarrollador = new JButton("Agregar Desarrollador");
        JButton btnGerente = new JButton("Agregar Gerente");
        JButton btnMostrar = new JButton("Mostrar Empleados");

        areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaTexto);

        panelBotones.add(btnDesarrollador);
        panelBotones.add(btnGerente);
        panelBotones.add(btnMostrar);

        add(panelBotones, BorderLayout.NORTH);
        getContentPane().add(scroll, BorderLayout.CENTER);

        // Acciones de los botones
        btnDesarrollador.addActionListener(e -> agregarDesarrollador());
        btnGerente.addActionListener(e -> agregarGerente());
        btnMostrar.addActionListener(e -> mostrarEmpleados());
    }

    private void agregarDesarrollador() {
        try {
            String nombre = JOptionPane.showInputDialog("Nombre:");
            if (nombre == null || nombre.isEmpty()) return;
            String id = JOptionPane.showInputDialog("ID:");
            if (id == null || id.isEmpty()) return;
            String salarioStr = JOptionPane.showInputDialog("Salario:");
            if (salarioStr == null || salarioStr.isEmpty()) return;
            double salario = Double.parseDouble(salarioStr);
            String lenguaje = JOptionPane.showInputDialog("Lenguaje de programación:");
            if (lenguaje == null || lenguaje.isEmpty()) return;
            empleados.add(new Desarrollador(nombre, id, salario, lenguaje));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un número válido para el salario.");
        }
    }

    private void agregarGerente() {
        try {
            String nombre = JOptionPane.showInputDialog("Nombre:");
            if (nombre == null || nombre.isEmpty()) return;
            String id = JOptionPane.showInputDialog("ID:");
            if (id == null || id.isEmpty()) return;
            String salarioStr = JOptionPane.showInputDialog("Salario:");
            if (salarioStr == null || salarioStr.isEmpty()) return;
            double salario = Double.parseDouble(salarioStr);
            String tamanoStr = JOptionPane.showInputDialog("Tamaño del equipo:");
            if (tamanoStr == null || tamanoStr.isEmpty()) return;
            int tamano = Integer.parseInt(tamanoStr);
            empleados.add(new Gerente(nombre, id, salario, tamano));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un número válido.");
        }
    }

    private void mostrarEmpleados() {
        if (empleados.isEmpty()) {
            areaTexto.setText("No hay empleados registrados.\n");
            return;
        }

        areaTexto.setText("");
        for (Empleado e : empleados) {
            areaTexto.append(e.mostrarInfo() + "\n-------------------\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GestionEmpleados().setVisible(true));
    }
}
