
package com.sgdc.modelo;

import java.time.LocalDateTime;

public abstract class Pedido {

    private final String codigo;
    private final String cliente;
    private final int cantidad;
    private final double montoBase;
    private final LocalDateTime fecha;

    public Pedido(String codigo, String cliente,
                  int cantidad, double montoBase) {

        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código es obligatorio.");
        }

        if (cliente == null || cliente.isBlank()) {
            throw new IllegalArgumentException("El cliente es obligatorio.");
        }

        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }

        if (montoBase <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que cero.");
        }

        this.codigo = codigo;
        this.cliente = cliente;
        this.cantidad = cantidad;
        this.montoBase = montoBase;
        this.fecha = LocalDateTime.now();
    }

    public abstract String obtenerModalidadPedido();

    public abstract double obtenerPorcentajeBase();

    public abstract double obtenerBonificacionVolumen();

    public String getCodigo() {
        return codigo;
    }

    public String getCliente() {
        return cliente;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getMontoBase() {
        return montoBase;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }
}
