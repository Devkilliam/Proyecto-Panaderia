package com.panaderiaaurora.vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ProveedorIngredienteVista extends JPanel {

    public JTextField txtProveedor = new JTextField(25);
    public JTextField txtIngrediente = new JTextField(25);
    public JTextField txtCosto = new JTextField(25);

    public JButton btnNuevo = new JButton("Nuevo");
    public JButton btnGuardar = new JButton("Guardar");
    public JButton btnActualizar = new JButton("Actualizar");
    public JButton btnEliminar = new JButton("Eliminar");
    public JButton btnConsultar = new JButton("Consultar");

    public DefaultTableModel modeloTabla =
            new DefaultTableModel(
                    new Object[]{
                        "ID Proveedor",
                        "ID Ingrediente",
                        "Costo referencial"
                    }, 0) {

        @Override
        public boolean isCellEditable(int fila, int columna) {
            return false;
        }
    };

    public JTable tabla = new JTable(modeloTabla);

    public ProveedorIngredienteVista() {

        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(248, 246, 241));

        setBorder(BorderFactory.createEmptyBorder(
                20, 20, 20, 20));

        JLabel titulo = new JLabel(
                "Administración de proveedores e ingredientes");

        titulo.setFont(new Font("SansSerif", Font.BOLD, 23));
        titulo.setForeground(new Color(39, 54, 70));

        JPanel formulario = new JPanel(new GridBagLayout());

        formulario.setBackground(Color.WHITE);

        formulario.setBorder(
                BorderFactory.createTitledBorder(
                        "Datos del proveedor e ingrediente"));

        GridBagConstraints g = new GridBagConstraints();

        g.insets = new Insets(8, 10, 8, 10);
        g.fill = GridBagConstraints.HORIZONTAL;

        agregarCampo(formulario, g, 0,
                "ID Proveedor:", txtProveedor);

        agregarCampo(formulario, g, 1,
                "ID Ingrediente:", txtIngrediente);

        agregarCampo(formulario, g, 2,
                "Costo referencial:", txtCosto);

        JPanel botones = new JPanel(new FlowLayout());

        botones.setOpaque(false);

        JButton[] listaBotones = {
            btnNuevo,
            btnGuardar,
            btnActualizar,
            btnEliminar,
            btnConsultar
        };

        for (JButton boton : listaBotones) {

            boton.setBackground(new Color(191, 111, 49));
            boton.setForeground(Color.WHITE);
            boton.setFocusPainted(false);

            botones.add(boton);
        }

        JPanel superior = new JPanel();

        superior.setOpaque(false);

        superior.setLayout(
                new BoxLayout(superior, BoxLayout.Y_AXIS));

        superior.add(titulo);
        superior.add(Box.createVerticalStrut(15));
        superior.add(formulario);
        superior.add(botones);

        tabla.setRowHeight(28);

        tabla.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scroll = new JScrollPane(tabla);

        scroll.setBorder(
                BorderFactory.createTitledBorder(
                        "Lista de proveedores e ingredientes"));

        add(superior, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
    }

    private void agregarCampo(
            JPanel panel,
            GridBagConstraints g,
            int fila,
            String etiqueta,
            JTextField campo) {

        g.gridx = 0;
        g.gridy = fila;
        g.weightx = 0;

        panel.add(new JLabel(etiqueta), g);

        g.gridx = 1;
        g.weightx = 1;

        panel.add(campo, g);
    }
}