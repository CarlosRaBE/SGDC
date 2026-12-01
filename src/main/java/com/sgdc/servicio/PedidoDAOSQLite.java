package com.sgdc.servicio;

import com.sgdc.modelo.Pedido;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PedidoDAOSQLite implements RepositorioPedidos {

    private static final String SQL_INSERTAR = """
            INSERT INTO pedidos (
                codigo, cliente, modalidad, cantidad,
                monto_base, porcentaje_descuento,
                monto_descuento, total_pagar, fecha
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

    @Override
    public void guardar(Pedido pedido, double porcentajeDescuento,
                        double montoDescuento, double totalPagar)
            throws SQLException {

        try (Connection conexion = ConexionSQLite.conectar();
             PreparedStatement sentencia =
                     conexion.prepareStatement(SQL_INSERTAR)) {

            sentencia.setString(1, pedido.getCodigo());
            sentencia.setString(2, pedido.getCliente());
            sentencia.setString(3, pedido.obtenerModalidadPedido());
            sentencia.setInt(4, pedido.getCantidad());
            sentencia.setDouble(5, pedido.getMontoBase());
            sentencia.setDouble(6, porcentajeDescuento);
            sentencia.setDouble(7, montoDescuento);
            sentencia.setDouble(8, totalPagar);
            sentencia.setString(9, pedido.getFecha().toString());

            sentencia.executeUpdate();
        }
    }
}