package com.sgdc.servicio;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class InicializadorBaseDatos {

    public static void crearTabla() throws SQLException {

        String sql = """
                CREATE TABLE IF NOT EXISTS pedidos (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    codigo TEXT NOT NULL UNIQUE,
                    cliente TEXT NOT NULL,
                    modalidad TEXT NOT NULL,
                    cantidad INTEGER NOT NULL,
                    monto_base REAL NOT NULL,
                    porcentaje_descuento REAL NOT NULL,
                    monto_descuento REAL NOT NULL,
                    total_pagar REAL NOT NULL,
                    fecha TEXT NOT NULL
                )
                """;

        try (Connection conexion = ConexionSQLite.conectar();
             Statement sentencia = conexion.createStatement()) {

            sentencia.execute(sql);
        }
    }

    private InicializadorBaseDatos() {
    }
}