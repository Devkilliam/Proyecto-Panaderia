
package com.panaderiaaurora.vista;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class RecetaIngredienteVista extends JPanel {

    public JTextField txtIdReceta = new JTextField(20);
    public JTextField txtIdIngrediente = new JTextField(20);
    public JTextField txtCantidad = new JTextField(20);

    public JButton btnNuevo = new JButton("Nuevo");
    public JButton btnGuardar = new JButton("Guardar");
    public JButton btnActualizar = new JButton("Actualizar");
    public JButton btnEliminar = new JButton("Eliminar");
    public JButton btnConsultar = new JButton("Consultar");

    public DefaultTableModel modelo;
    public JTable tabla;

    public RecetaIngredienteVista() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titulo = new JLabel("Ingredientes de Recetas");
        titulo.setFont(new Font("Arial", Font.BOLD, 22));

        JPanel formulario = new JPanel(new GridLayout(3, 2, 10, 10));

        formulario.add(new JLabel("ID Receta:"));
        formulario.add(txtIdReceta);

        formulario.add(new JLabel("ID Ingrediente:"));
        formulario.add(txtIdIngrediente);

        formulario.add(new JLabel("Cantidad requerida:"));
        formulario.add(txtCantidad);

        JPanel botones = new JPanel(new FlowLayout());

        botones.add(btnNuevo);
        botones.add(btnGuardar);
        botones.add(btnActualizar);
        botones.add(btnEliminar);
        botones.add(btnConsultar);

        JPanel superior = new JPanel(new BorderLayout(10, 10));
        superior.add(titulo, BorderLayout.NORTH);
        superior.add(formulario, BorderLayout.CENTER);
        superior.add(botones, BorderLayout.SOUTH);

        modelo = new DefaultTableModel(
                new String[]{
                    "ID Receta", "ID Ingrediente", "Cantidad"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        add(superior, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }
}
