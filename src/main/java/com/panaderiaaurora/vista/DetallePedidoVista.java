
package com.panaderiaaurora.vista;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class DetallePedidoVista extends JPanel {

    public JTextField txtIdDetalle = new JTextField(20);
    public JTextField txtIdPedido = new JTextField(20);
    public JTextField txtIdProducto = new JTextField(20);
    public JTextField txtCantidad = new JTextField(20);
    public JTextField txtPrecioUnitario = new JTextField(20);

    public JButton btnNuevo = new JButton("Nuevo");
    public JButton btnGuardar = new JButton("Guardar");
    public JButton btnActualizar = new JButton("Actualizar");
    public JButton btnEliminar = new JButton("Eliminar");
    public JButton btnConsultar = new JButton("Consultar");

    public DefaultTableModel modelo;
    public JTable tabla;

    public DetallePedidoVista() {

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titulo = new JLabel("Gestión de Detalles de Pedido");
        titulo.setFont(new Font("Arial", Font.BOLD, 22));

        txtIdDetalle.setEditable(false);
        txtPrecioUnitario.setEditable(false);

        JPanel formulario = new JPanel(new GridLayout(5, 2, 10, 10));

        formulario.add(new JLabel("ID Detalle:"));
        formulario.add(txtIdDetalle);

        formulario.add(new JLabel("ID Pedido:"));
        formulario.add(txtIdPedido);

        formulario.add(new JLabel("ID Producto:"));
        formulario.add(txtIdProducto);

        formulario.add(new JLabel("Cantidad:"));
        formulario.add(txtCantidad);

        formulario.add(new JLabel("Precio Unitario:"));
        formulario.add(txtPrecioUnitario);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));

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
                    "ID Detalle",
                    "ID Pedido",
                    "ID Producto",
                    "Cantidad",
                    "Precio Unitario"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setRowHeight(25);

        add(superior, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }
}
