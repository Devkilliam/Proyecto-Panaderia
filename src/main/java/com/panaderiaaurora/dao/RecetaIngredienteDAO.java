
package com.panaderiaaurora.dao;

import com.panaderiaaurora.modelo.RecetaIngrediente;
import java.sql.*;
import java.util.*;
import oracle.jdbc.OracleTypes;

public class RecetaIngredienteDAO {

    private final Connection conexion;

    public RecetaIngredienteDAO(Connection conexion) {
        this.conexion = conexion;
    }

    public void crear(RecetaIngrediente r) throws SQLException {
        String sql = "{call PKG_RECETA_ING.crear(?,?,?)}";

        try (CallableStatement cs = conexion.prepareCall(sql)) {
            cs.setLong(1, r.getIdReceta());
            cs.setLong(2, r.getIdIngrediente());
            cs.setDouble(3, r.getCantidadRequerida());
            cs.execute();
            conexion.commit();
        } catch (SQLException e) {
            conexion.rollback();
            throw e;
        }
    }

    public List<RecetaIngrediente> consultar(Long idReceta)
            throws SQLException {

        List<RecetaIngrediente> lista = new ArrayList<>();
        String sql = "{call PKG_RECETA_ING.consultar(?,?)}";

        try (CallableStatement cs = conexion.prepareCall(sql)) {
            cs.setLong(1, idReceta);
            cs.registerOutParameter(2, OracleTypes.CURSOR);
            cs.execute();

            try (ResultSet rs = (ResultSet) cs.getObject(2)) {
                while (rs.next()) {
                    RecetaIngrediente r = new RecetaIngrediente();

                    r.setIdReceta(rs.getLong("ID_RECETA"));
                    r.setIdIngrediente(rs.getLong("ID_INGREDIENTE"));
                    r.setCantidadRequerida(
                            rs.getDouble("CANTIDAD_REQUERIDA"));

                    lista.add(r);
                }
            }
        }

        return lista;
    }

    public void actualizar(RecetaIngrediente r)
            throws SQLException {

        String sql = "{call PKG_RECETA_ING.actualizar(?,?,?)}";

        try (CallableStatement cs = conexion.prepareCall(sql)) {
            cs.setLong(1, r.getIdReceta());
            cs.setLong(2, r.getIdIngrediente());
            cs.setDouble(3, r.getCantidadRequerida());
            cs.execute();
            conexion.commit();
        } catch (SQLException e) {
            conexion.rollback();
            throw e;
        }
    }

    public void eliminar(Long idReceta, Long idIngrediente)
            throws SQLException {

        String sql = "{call PKG_RECETA_ING.eliminar(?,?)}";

        try (CallableStatement cs = conexion.prepareCall(sql)) {
            cs.setLong(1, idReceta);
            cs.setLong(2, idIngrediente);
            cs.execute();
            conexion.commit();
        } catch (SQLException e) {
            conexion.rollback();
            throw e;
        }
    }
}
