
package com.sgdc.funcional;

import com.sgdc.modelo.Pedido;

public class EstrategiasFuncionales {

    public static final CalculadorDescuento CALCULADOR =
            pedido -> Math.min(
                    0.25,
                    pedido.obtenerPorcentajeBase()
                    + pedido.obtenerBonificacionVolumen()
                    + (pedido.getMontoBase() >= 25000 ? 0.02 : 0.0)
            );

    private EstrategiasFuncionales() {
    }
}
