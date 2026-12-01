package com.sgdc.servicio;

import com.sgdc.funcional.EstrategiasFuncionales;
import com.sgdc.modelo.Pedido;
import java.sql.SQLException;

public class ServicioCafeteria {

    private final RepositorioPedidos repositorio;

    public ServicioCafeteria(RepositorioPedidos repositorio) {
        this.repositorio = repositorio;
    }

    public String procesarPedido(Pedido pedido) {

        double porcentaje = EstrategiasFuncionales.CALCULADOR
                .calcularPorcentaje(pedido);

        double montoDescuento = pedido.getMontoBase() * porcentaje;

        double totalPagar = pedido.getMontoBase() - montoDescuento;

        try {
            repositorio.guardar(
                    pedido,
                    porcentaje,
                    montoDescuento,
                    totalPagar
            );

            return String.format(
                    """
                    PEDIDO REGISTRADO
                    Código: %s
                    Cliente: %s
                    Modalidad: %s
                    Cantidad: %d
                    Monto base: $%.2f
                    Descuento: %.0f%%
                    Valor descontado: $%.2f
                    TOTAL A PAGAR: $%.2f
                    """,
                    pedido.getCodigo(),
                    pedido.getCliente(),
                    pedido.obtenerModalidadPedido(),
                    pedido.getCantidad(),
                    pedido.getMontoBase(),
                    porcentaje * 100,
                    montoDescuento,
                    totalPagar
            );

        } catch (SQLException e) {
            return "No fue posible guardar el pedido: " + e.getMessage();
        }
    }
}