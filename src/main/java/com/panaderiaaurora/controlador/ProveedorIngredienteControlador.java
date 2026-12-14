package com.panaderiaaurora.controlador;

import com.panaderiaaurora.dao.ProveedorIngredienteDAO;
import com.panaderiaaurora.modelo.ProveedorIngrediente;
import com.panaderiaaurora.vista.ProveedorIngredienteVista;
import javax.swing.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class ProveedorIngredienteControlador {

    private final ProveedorIngredienteDAO dao;
    private final ProveedorIngredienteVista vista;

    public ProveedorIngredienteControlador(
            ProveedorIngredienteDAO dao,
            ProveedorIngredienteVista vista) {

        this.dao = dao;
        this.vista = vista;

        vista.btnNuevo.addActionListener(e -> nuevo());
        vista.btnGuardar.addActionListener(e -> guardar());
        vista.btnActualizar.addActionListener(e -> actualizar());
        vista.btnEliminar.addActionListener(e -> eliminar());
        vista.btnConsultar.addActionListener(e -> consultar());

        vista.tabla.getSelectionModel()
                .addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                seleccionar();
            }
        });

        consultar();
    }

    private void nuevo() {

        vista.tabla.clearSelection();

        vista.txtProveedor.setText("");
        vista.txtIngrediente.setText("");
        vista.txtCosto.setText("");

        vista.txtProveedor.setEditable(true);
        vista.txtIngrediente.setEditable(true);

        vista.txtProveedor.requestFocus();
    }

    private void guardar() {

        try {

            ProveedorIngrediente dato = leerFormulario();

            dao.crear(dato);
            dao.confirmarCambios();

            JOptionPane.showMessageDialog(
                    vista,
                    "Registro guardado correctamente.");

            consultar();

        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void actualizar() {

        try {

            if (vista.tabla.getSelectedRow() < 0) {

                JOptionPane.showMessageDialog(
                        vista,
                        "Selecciona un registro de la tabla.");

                return;
            }

            ProveedorIngrediente dato = leerFormulario();

            dao.actualizar(dato);
            dao.confirmarCambios();

            JOptionPane.showMessageDialog(
                    vista,
                    "Registro actualizado correctamente.");

            consultar();

        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void eliminar() {

        try {

            if (vista.tabla.getSelectedRow() < 0) {

                JOptionPane.showMessageDialog(
                        vista,
                        "Selecciona un registro de la tabla.");

                return;
            }

            int respuesta = JOptionPane.showConfirmDialog(
                    vista,
                    "¿Deseas eliminar este registro?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION);

            if (respuesta == JOptionPane.YES_OPTION) {

                Long idProveedor = Long.parseLong(
                        vista.txtProveedor.getText());

                Long idIngrediente = Long.parseLong(
                        vista.txtIngrediente.getText());

                dao.eliminar(idProveedor, idIngrediente);
                dao.confirmarCambios();

                JOptionPane.showMessageDialog(
                        vista,
                        "Registro eliminado correctamente.");

                consultar();
            }

        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void consultar() {

        try {

            List<ProveedorIngrediente> lista = dao.consultar();

            vista.modeloTabla.setRowCount(0);

            for (ProveedorIngrediente dato : lista) {

                vista.modeloTabla.addRow(new Object[]{
                    dato.getIdProveedor(),
                    dato.getIdIngrediente(),
                    dato.getCostoReferencial()
                });
            }

            nuevo();

        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void seleccionar() {

        int fila = vista.tabla.getSelectedRow();

        if (fila >= 0) {

            vista.txtProveedor.setText(
                    vista.modeloTabla
                            .getValueAt(fila, 0).toString());

            vista.txtIngrediente.setText(
                    vista.modeloTabla
                            .getValueAt(fila, 1).toString());

            Object costo = vista.modeloTabla
                    .getValueAt(fila, 2);

            vista.txtCosto.setText(
                    costo == null ? "" : costo.toString());

            vista.txtProveedor.setEditable(false);
            vista.txtIngrediente.setEditable(false);
        }
    }

    private ProveedorIngrediente leerFormulario()
            throws Exception {

        String proveedor = vista.txtProveedor.getText().trim();
        String ingrediente = vista.txtIngrediente.getText().trim();
        String costo = vista.txtCosto.getText().trim();

        if (proveedor.isEmpty() || ingrediente.isEmpty()) {

            throw new Exception(
                    "Debes ingresar el proveedor y el ingrediente.");
        }

        Long idProveedor = Long.parseLong(proveedor);
        Long idIngrediente = Long.parseLong(ingrediente);

        BigDecimal costoReferencial = costo.isEmpty()
                ? null : new BigDecimal(costo);

        if (idProveedor <= 0 || idIngrediente <= 0) {
            throw new Exception("Los ID deben ser mayores a cero.");
        }

        if (costoReferencial != null
                && costoReferencial.signum() < 0) {

            throw new Exception(
                    "El costo no puede ser negativo.");
        }

        ProveedorIngrediente dato =
                new ProveedorIngrediente();

        dato.setIdProveedor(idProveedor);
        dato.setIdIngrediente(idIngrediente);
        dato.setCostoReferencial(costoReferencial);

        return dato;
    }

    private void mostrarError(Exception ex) {

        try {
            dao.revertirCambios();

        } catch (SQLException error) {
            System.err.println(error.getMessage());
        }

        JOptionPane.showMessageDialog(
                vista,
                "Error: " + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
    }
}