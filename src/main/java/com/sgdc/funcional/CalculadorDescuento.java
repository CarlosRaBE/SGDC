
package com.sgdc.funcional;

import com.sgdc.modelo.Pedido;

@FunctionalInterface
public interface CalculadorDescuento {

    double calcularPorcentaje(Pedido pedido);
}
