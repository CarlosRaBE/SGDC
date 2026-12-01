
package com.sgdc.modelo;

public class PedidoComboCafeteria extends Pedido {

    public PedidoComboCafeteria(String codigo, String cliente,
                                int cantidad, double montoBase) {
        super(codigo, cliente, cantidad, montoBase);
    }

    @Override
    public String obtenerModalidadPedido() {
        return "Combo cafetería";
    }

    @Override
    public double obtenerPorcentajeBase() {
        return 0.15;
    }

    @Override
    public double obtenerBonificacionVolumen() {
        return getCantidad() >= 2 ? 0.05 : 0.0;
    }
}
