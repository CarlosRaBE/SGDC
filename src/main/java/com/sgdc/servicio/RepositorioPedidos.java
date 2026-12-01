package com.sgdc.servicio;

import com.sgdc.modelo.Pedido;
import java.sql.SQLException;

public interface RepositorioPedidos {

    void guardar(Pedido pedido, double porcentajeDescuento,
                 double montoDescuento, double totalPagar)
            throws SQLException;
}