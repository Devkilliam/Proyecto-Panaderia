package com.panaderiaaurora.controlador;

import com.panaderiaaurora.dao.EmpleadoDAO;
import com.panaderiaaurora.modelo.Empleado;
import com.panaderiaaurora.vista.EmpleadoVista;
import javax.swing.*;
import java.sql.SQLException;
import java.util.List;

public class EmpleadoControlador {

    private final EmpleadoDAO dao;
    private final EmpleadoVista vista;

    public EmpleadoControlador(
            EmpleadoDAO dao, EmpleadoVista vista) {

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
                seleccionarEmpleado();
            }
        });

        consultar();
    }

    private void nuevo() {

        vista.tabla.clearSelection();

        vista.txtId.setText("");
        vista.txtNombre.setText("");
        vista.txtRol.setText("");

        vista.txtNombre.requestFocus();
    }

    private void guardar() {

        try {

            Empleado empleado = leerFormulario();

            dao.crear(empleado);
            dao.confirmarCambios();

            JOptionPane.showMessageDialog(
                    vista,
                    "Empleado registrado correctamente.");

            nuevo();
            consultar();

        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void actualizar() {

        try {

            if (vista.txtId.getText().isEmpty()) {

                JOptionPane.showMessageDialog(
                        vista,
                        "Selecciona un empleado.");

                return;
            }

            Empleado empleado = leerFormulario();

            empleado.setIdEmpleado(
                    Long.parseLong(vista.txtId.getText()));

            dao.actualizar(empleado);
            dao.confirmarCambios();

            JOptionPane.showMessageDialog(
                    vista,
                    "Empleado actualizado correctamente.");

            nuevo();
            consultar();

        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void eliminar() {

        try {

            if (vista.txtId.getText().isEmpty()) {

                JOptionPane.showMessageDialog(
                        vista,
                        "Selecciona un empleado.");

                return;
            }

            int respuesta = JOptionPane.showConfirmDialog(
                    vista,
                    "¿Deseas eliminar este empleado?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION);

            if (respuesta == JOptionPane.YES_OPTION) {

                Long id = Long.parseLong(
                        vista.txtId.getText());

                dao.eliminar(id);
                dao.confirmarCambios();

                JOptionPane.showMessageDialog(
                        vista,
                        "Empleado eliminado correctamente.");

                nuevo();
                consultar();
            }

        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void consultar() {

        try {

            List<Empleado> empleados = dao.consultar(null);

            vista.modeloTabla.setRowCount(0);

            for (Empleado empleado : empleados) {

                vista.modeloTabla.addRow(new Object[]{
                    empleado.getIdEmpleado(),
                    empleado.getNombre(),
                    empleado.getRol()
                });
            }

            nuevo();

        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void seleccionarEmpleado() {

        int fila = vista.tabla.getSelectedRow();

        if (fila >= 0) {

            vista.txtId.setText(
                    vista.modeloTabla
                            .getValueAt(fila, 0).toString());

            vista.txtNombre.setText(
                    vista.modeloTabla
                            .getValueAt(fila, 1).toString());

            vista.txtRol.setText(
                    vista.modeloTabla
                            .getValueAt(fila, 2).toString());
        }
    }

    private Empleado leerFormulario() throws Exception {

        String nombre = vista.txtNombre.getText().trim();
        String rol = vista.txtRol.getText().trim();

        if (nombre.isEmpty()) {
            throw new Exception("El nombre es obligatorio.");
        }

        if (rol.isEmpty()) {
            throw new Exception("El rol es obligatorio.");
        }

        Empleado empleado = new Empleado();

        empleado.setNombre(nombre);
        empleado.setRol(rol);

        return empleado;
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