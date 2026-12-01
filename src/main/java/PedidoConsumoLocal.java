
package com.sgdc.modelo;

public class PedidoConsumoLocal extends Pedido {

    public PedidoConsumoLocal(String codigo, String cliente,
                              int cantidad, double montoBase) {
        super(codigo, cliente, cantidad, montoBase);
    }

    @Override
    public String obtenerModalidadPedido() {
        return "Consumo local";
    }

    @Override
    public double obtenerPorcentajeBase() {
        return 0.10;
    }

    @Override
    public double obtenerBonificacionVolumen() {
        return getCantidad() >= 3 ? 0.04 : 0.0;
    }
}
