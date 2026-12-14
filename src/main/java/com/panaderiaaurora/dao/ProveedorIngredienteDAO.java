package com.panaderiaaurora.dao;

import com.panaderiaaurora.modelo.ProveedorIngrediente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProveedorIngredienteDAO {

    private final Connection conexion;

    public ProveedorIngredienteDAO(Connection conexion) {
        this.conexion = conexion;
    }

    public void crear(ProveedorIngrediente dato)
            throws SQLException {

        try (CallableStatement cs = conexion.prepareCall(
                "{call PR_PROV_ING_CREAR(?, ?, ?)}")) {

            cs.setLong(1, dato.getIdProveedor());
            cs.setLong(2, dato.getIdIngrediente());
            cs.setBigDecimal(3, dato.getCostoReferencial());

            cs.execute();
        }
    }

    public List<ProveedorIngrediente> consultar()
            throws SQLException {

        List<ProveedorIngrediente> lista = new ArrayList<>();

        try (CallableStatement cs = conexion.prepareCall(
                "{call PR_PROV_ING_CONSULTAR(?, ?, ?)}")) {

            cs.setNull(1, Types.NUMERIC);
            cs.setNull(2, Types.NUMERIC);
            cs.registerOutParameter(3, Types.REF_CURSOR);

            cs.execute();

            try (ResultSet rs = (ResultSet) cs.getObject(3)) {

                while (rs.next()) {

                    ProveedorIngrediente dato =
                            new ProveedorIngrediente();

                    dato.setIdProveedor(
                            rs.getLong("ID_PROVEEDOR"));

                    dato.setIdIngrediente(
                            rs.getLong("ID_INGREDIENTE"));

                    dato.setCostoReferencial(
                            rs.getBigDecimal("COSTO_REFERENCIAL"));

                    lista.add(dato);
                }
            }
        }

        return lista;
    }

    public void actualizar(ProveedorIngrediente dato)
            throws SQLException {

        try (CallableStatement cs = conexion.prepareCall(
                "{call PR_PROV_ING_ACTUALIZAR(?, ?, ?)}")) {

            cs.setLong(1, dato.getIdProveedor());
            cs.setLong(2, dato.getIdIngrediente());
            cs.setBigDecimal(3, dato.getCostoReferencial());

            cs.execute();
        }
    }

    public void eliminar(Long idProveedor, Long idIngrediente)
            throws SQLException {

        try (CallableStatement cs = conexion.prepareCall(
                "{call PR_PROV_ING_ELIMINAR(?, ?)}")) {

            cs.setLong(1, idProveedor);
            cs.setLong(2, idIngrediente);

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