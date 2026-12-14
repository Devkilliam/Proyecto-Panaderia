package com.panaderiaaurora.dao;

import com.panaderiaaurora.modelo.Empleado;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO {

    private final Connection conexion;

    public EmpleadoDAO(Connection conexion) {
        this.conexion = conexion;
    }

    public void crear(Empleado empleado) throws SQLException {

        try (CallableStatement cs = conexion.prepareCall(
                "{call PR_EMPLEADO_CREAR(?, ?, ?)}")) {

            cs.setString(1, empleado.getNombre());
            cs.setString(2, empleado.getRol());
            cs.registerOutParameter(3, Types.NUMERIC);
            cs.execute();

            empleado.setIdEmpleado(cs.getLong(3));
        }
    }

    public List<Empleado> consultar(Long id) throws SQLException {

        List<Empleado> lista = new ArrayList<>();

        try (CallableStatement cs = conexion.prepareCall(
                "{call PR_EMPLEADO_CONSULTAR(?, ?)}")) {

            if (id == null) {
                cs.setNull(1, Types.NUMERIC);
            } else {
                cs.setLong(1, id);
            }

            cs.registerOutParameter(2, Types.REF_CURSOR);
            cs.execute();

            try (ResultSet rs = (ResultSet) cs.getObject(2)) {

                while (rs.next()) {

                    Empleado empleado = new Empleado();

                    empleado.setIdEmpleado(
                            rs.getLong("ID_EMPLEADO"));

                    empleado.setNombre(
                            rs.getString("NOMBRE"));

                    empleado.setRol(
                            rs.getString("ROL"));

                    lista.add(empleado);
                }
            }
        }

        return lista;
    }

    public void actualizar(Empleado empleado)
            throws SQLException {

        try (CallableStatement cs = conexion.prepareCall(
                "{call PR_EMPLEADO_ACTUALIZAR(?, ?, ?)}")) {

            cs.setLong(1, empleado.getIdEmpleado());
            cs.setString(2, empleado.getNombre());
            cs.setString(3, empleado.getRol());
            cs.execute();
        }
    }

    public void eliminar(Long id) throws SQLException {

        try (CallableStatement cs = conexion.prepareCall(
                "{call PR_EMPLEADO_ELIMINAR(?)}")) {

            cs.setLong(1, id);
            cs.execute();
        }
    }

    public void confirmarCambios() throws SQLException {
        conexion.commit();
    }

    public void revertirCambios() throws SQLException {
        conexion.rollback();
    }
}