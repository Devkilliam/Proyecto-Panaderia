
package com.panaderiaaurora.controlador;

import com.panaderiaaurora.dao.RecetaIngredienteDAO;
import com.panaderiaaurora.modelo.RecetaIngrediente;
import com.panaderiaaurora.vista.RecetaIngredienteVista;

import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;

public class RecetaIngredienteControlador {

    private final RecetaIngredienteDAO dao;
    private final RecetaIngredienteVista vista;

    public RecetaIngredienteControlador(
            RecetaIngredienteDAO dao,
            RecetaIngredienteVista vista) {

        this.dao = dao;
        this.vista = vista;

        vista.btnNuevo.addActionListener(e -> limpiar());
        vista.btnGuardar.addActionListener(e -> guardar());
        vista.btnActualizar.addActionListener(e -> actualizar());
        vista.btnEliminar.addActionListener(e -> eliminar());
        vista.btnConsultar.addActionListener(e -> consultar());

        vista.tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionar();
            }
        });
    }

    private RecetaIngrediente obtenerDatos() {
        RecetaIngrediente r = new RecetaIngrediente();

        r.setIdReceta(Long.parseLong(
                vista.txtIdReceta.getText().trim()));

        r.setIdIngrediente(Long.parseLong(
                vista.txtIdIngrediente.getText().trim()));

        r.setCantidadRequerida(Double.parseDouble(
                vista.txtCantidad.getText().trim()));

        if (r.getIdReceta() <= 0
                || r.getIdIngrediente() <= 0
                || !Double.isFinite(r.getCantidadRequerida())
                || r.getCantidadRequerida() <= 0) {
            throw new IllegalArgumentException(
                    "Los IDs y la cantidad deben ser mayores que cero.");
        }

        return r;
    }

    private void guardar() {
        try {
            RecetaIngrediente r = obtenerDatos();
            dao.crear(r);
            mensaje("Ingrediente agregado correctamente.");
            consultar();
        } catch (NumberFormatException e) {
            mensaje("Ingresa números válidos.");
        } catch (IllegalArgumentException e) {
            mensaje(e.getMessage());
        } catch (SQLException e) {
            error(e);
        }
    }

    private void actualizar() {
        try {
            RecetaIngrediente r = obtenerDatos();
            dao.actualizar(r);
            mensaje("Cantidad actualizada correctamente.");
            consultar();
        } catch (NumberFormatException e) {
            mensaje("Ingresa números válidos.");
        } catch (IllegalArgumentException e) {
            mensaje(e.getMessage());
        } catch (SQLException e) {
            error(e);
        }
    }

    private void eliminar() {
        try {
            Long receta = Long.parseLong(
                    vista.txtIdReceta.getText().trim());

            Long ingrediente = Long.parseLong(
                    vista.txtIdIngrediente.getText().trim());

            int respuesta = JOptionPane.showConfirmDialog(
                    vista,
                    "¿Eliminar este ingrediente de la receta?",
                    "Confirmación",
                    JOptionPane.YES_NO_OPTION
            );

            if (respuesta != JOptionPane.YES_OPTION) {
                return;
            }

            dao.eliminar(receta, ingrediente);
            mensaje("Ingrediente eliminado correctamente.");
            consultar();

        } catch (NumberFormatException e) {
            mensaje("Selecciona una receta y un ingrediente.");
        } catch (SQLException e) {
            error(e);
        }
    }

    private void consultar() {
        try {
            Long id = Long.parseLong(
                    vista.txtIdReceta.getText().trim());

            List<RecetaIngrediente> lista = dao.consultar(id);

            vista.modelo.setRowCount(0);

            for (RecetaIngrediente r : lista) {
                vista.modelo.addRow(new Object[]{
                    r.getIdReceta(),
                    r.getIdIngrediente(),
                    r.getCantidadRequerida()
                });
            }
        } catch (NumberFormatException e) {
            mensaje("Ingresa el ID de la receta para consultar.");
        } catch (SQLException e) {
            error(e);
        }
    }

    private void seleccionar() {
        int fila = vista.tabla.getSelectedRow();

        if (fila < 0) {
            return;
        }

        fila = vista.tabla.convertRowIndexToModel(fila);

        vista.txtIdReceta.setText(
                vista.modelo.getValueAt(fila, 0).toString());

        vista.txtIdIngrediente.setText(
                vista.modelo.getValueAt(fila, 1).toString());

        vista.txtCantidad.setText(
                vista.modelo.getValueAt(fila, 2).toString());
    }

    private void limpiar() {
        vista.tabla.clearSelection();
        vista.txtIdReceta.setText("");
        vista.txtIdIngrediente.setText("");
        vista.txtCantidad.setText("");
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
