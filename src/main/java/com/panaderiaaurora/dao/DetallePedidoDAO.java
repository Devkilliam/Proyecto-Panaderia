
package com.panaderiaaurora.dao;

import com.panaderiaaurora.modelo.DetallePedido;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import oracle.jdbc.OracleTypes;

public class DetallePedidoDAO {

    private final Connection conexion;

    public DetallePedidoDAO(Connection conexion) {
        this.conexion = conexion;
    }

    public Long crear(DetallePedido detalle) throws SQLException {

        String sql = "{call PKG_DETALLE_PEDIDO.crear(?,?,?,?)}";

        try (CallableStatement cs = conexion.prepareCall(sql)) {

            cs.setLong(1, detalle.getIdPedido());
            cs.setLong(2, detalle.getIdProducto());
            cs.setInt(3, detalle.getCantidad());
            cs.registerOutParameter(4, Types.NUMERIC);

            cs.execute();

            Long idGenerado = cs.getLong(4);
            conexion.commit();

            return idGenerado;

        } catch (SQLException e) {
            conexion.rollback();
            throw e;
        }
    }

    public List<DetallePedido> consultar(Long idDetalle)
            throws SQLException {

        List<DetallePedido> lista = new ArrayList<>();

        String sql = "{call PKG_DETALLE_PEDIDO.consultar(?,?)}";

        try (CallableStatement cs = conexion.prepareCall(sql)) {

            if (idDetalle == null) {
                cs.setNull(1, Types.NUMERIC);
            } else {
                cs.setLong(1, idDetalle);
            }

            cs.registerOutParameter(2, OracleTypes.CURSOR);
            cs.execute();

            try (ResultSet rs = (ResultSet) cs.getObject(2)) {

                while (rs.next()) {

                    DetallePedido detalle = new DetallePedido();

                    detalle.setIdDetalle(
                            rs.getLong("ID_DETALLE"));

                    detalle.setIdPedido(
                            rs.getLong("ID_PEDIDO"));

                    detalle.setIdProducto(
                            rs.getLong("ID_PRODUCTO"));

                    detalle.setCantidad(
                            rs.getInt("CANTIDAD"));

                    detalle.setPrecioUnitario(
                            rs.getDouble("PRECIO_UNITARIO"));

                    lista.add(detalle);
                }
            }
        }

        return lista;
    }

    public void actualizar(DetallePedido detalle)
            throws SQLException {

        String sql = "{call PKG_DETALLE_PEDIDO.actualizar(?,?)}";

        try (CallableStatement cs = conexion.prepareCall(sql)) {

            cs.setLong(1, detalle.getIdDetalle());
            cs.setInt(2, detalle.getCantidad());

            cs.execute();
            conexion.commit();

        } catch (SQLException e) {
            conexion.rollback();
            throw e;
        }
    }

    public void eliminar(Long idDetalle) throws SQLException {

        String sql = "{call PKG_DETALLE_PEDIDO.eliminar(?)}";

        try (CallableStatement cs = conexion.prepareCall(sql)) {

            cs.setLong(1, idDetalle);

            cs.execute();
            conexion.commit();

        } catch (SQLException e) {
            conexion.rollback();
            throw e;
        }
    }
}
