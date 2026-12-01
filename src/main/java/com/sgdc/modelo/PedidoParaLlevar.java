package com.sgdc.modelo;

public class PedidoParaLlevar extends Pedido {

    public PedidoParaLlevar(String codigo, String cliente,
                            int cantidad, double montoBase) {
        super(codigo, cliente, cantidad, montoBase);
    }

    @Override
    public String obtenerModalidadPedido() {
        return "Para llevar";
    }

    @Override
    public double obtenerPorcentajeBase() {
        return 0.05;
    }

    @Override
    public double obtenerBonificacionVolumen() {
        return getCantidad() >= 2 ? 0.03 : 0.0;
    }
}