
package com.panaderiaaurora.controlador;

import com.panaderiaaurora.dao.DetallePedidoDAO;
import com.panaderiaaurora.modelo.DetallePedido;
import com.panaderiaaurora.vista.DetallePedidoVista;

import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;

public class DetallePedidoControlador {

    private final DetallePedidoDAO dao;
    private final DetallePedidoVista vista;

    public DetallePedidoControlador(
            DetallePedidoDAO dao,
            DetallePedidoVista vista) {

        this.dao = dao;
        this.vista = vista;

        vista.btnNuevo.addActionListener(e -> limpiar());
        vista.btnGuardar.addActionListener(e -> guardar());
        vista.btnActualizar.addActionListener(e -> actualizar());
        vista.btnEliminar.addActionListener(e -> eliminar());
        vista.btnConsultar.addActionListener(e -> consultar());

        vista.tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionarRegistro();
            }
        });

        consultar();
    }

    private long leerId(String texto, String campo) {
        long valor = Long.parseLong(texto.trim());

        if (valor <= 0) {
            throw new IllegalArgumentException(
                    campo + " debe ser mayor que cero.");
        }

        return valor;
    }

    private int leerCantidad() {
        int cantidad = Integer.parseInt(
                vista.txtCantidad.getText().trim());

        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad debe ser mayor que cero.");
        }

        return cantidad;
    }

    private void guardar() {
        try {
            DetallePedido detalle = new DetallePedido();

            detalle.setIdPedido(leerId(
                    vista.txtIdPedido.getText(), "ID Pedido"));

            detalle.setIdProducto(leerId(
                    vista.txtIdProducto.getText(), "ID Producto"));

            detalle.setCantidad(leerCantidad());

            Long idGenerado = dao.crear(detalle);

            JOptionPane.showMessageDialog(
                    vista,
                    "Detalle guardado correctamente.\n"
                    + "ID generado: " + idGenerado
            );

            limpiar();
            consultar();

        } catch (NumberFormatException e) {
            mensaje("Ingresa números enteros válidos.");
        } catch (IllegalArgumentException e) {
            mensaje(e.getMessage());
        } catch (SQLException e) {
            error(e);
        }
    }

    private void actualizar() {
        try {
            DetallePedido detalle = new DetallePedido();

            detalle.setIdDetalle(leerId(
                    vista.txtIdDetalle.getText(), "ID Detalle"));

            detalle.setCantidad(leerCantidad());

            dao.actualizar(detalle);

            mensaje("Detalle actualizado correctamente.");
            consultar();

        } catch (NumberFormatException e) {
            mensaje("Selecciona un detalle e ingresa una cantidad válida.");
        } catch (IllegalArgumentException e) {
            mensaje(e.getMessage());
        } catch (SQLException e) {
            error(e);
        }
    }

    private void eliminar() {
        try {
            long idDetalle = leerId(
                    vista.txtIdDetalle.getText(), "ID Detalle");

            int respuesta = JOptionPane.showConfirmDialog(
                    vista,
                    "¿Deseas eliminar el detalle ID " + idDetalle + "?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION
            );

            if (respuesta != JOptionPane.YES_OPTION) {
                return;
            }

            dao.eliminar(idDetalle);

            mensaje("Detalle eliminado correctamente.");
            limpiar();
            consultar();

        } catch (NumberFormatException e) {
            mensaje("Selecciona un detalle para eliminar.");
        } catch (IllegalArgumentException e) {
            mensaje(e.getMessage());
        } catch (SQLException e) {
            error(e);
        }
    }

    private void consultar() {
        try {
            List<DetallePedido> lista = dao.consultar(null);

            vista.modelo.setRowCount(0);

            for (DetallePedido detalle : lista) {
                vista.modelo.addRow(new Object[]{
                    detalle.getIdDetalle(),
                    detalle.getIdPedido(),
                    detalle.getIdProducto(),
                    detalle.getCantidad(),
                    detalle.getPrecioUnitario()
                });
            }

        } catch (SQLException e) {
            error(e);
        }
    }

    private void seleccionarRegistro() {
        int fila = vista.tabla.getSelectedRow();

        if (fila < 0) {
            return;
        }

        fila = vista.tabla.convertRowIndexToModel(fila);

        vista.txtIdDetalle.setText(
                String.valueOf(vista.modelo.getValueAt(fila, 0)));

        vista.txtIdPedido.setText(
                String.valueOf(vista.modelo.getValueAt(fila, 1)));

        vista.txtIdProducto.setText(
                String.valueOf(vista.modelo.getValueAt(fila, 2)));

        vista.txtCantidad.setText(
                String.valueOf(vista.modelo.getValueAt(fila, 3)));

        Object precio = vista.modelo.getValueAt(fila, 4);

        vista.txtPrecioUnitario.setText(
                precio == null ? "" : precio.toString());
    }

    private void limpiar() {
        vista.tabla.clearSelection();

        vista.txtIdDetalle.setText("");
        vista.txtIdPedido.setText("");
        vista.txtIdProducto.setText("");
        vista.txtCantidad.setText("");
        vista.txtPrecioUnitario.setText("");
    }

    private void mensaje(String texto) {
        JOptionPane.showMessageDialog(vista, texto);
    }

    private void error(SQLException e) {
        JOptionPane.showMessageDialog(
                vista,
                "Error de Oracle:\n" + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
