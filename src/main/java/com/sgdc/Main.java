package com.sgdc;

import com.sgdc.servicio.ConexionSQLite;
import com.sgdc.servicio.PedidoDAOSQLite;
import com.sgdc.servicio.InicializadorBaseDatos;
import com.sgdc.servicio.ServicioCafeteria;
import com.sgdc.vista.VentanaCafeteria;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import java.sql.Connection;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        System.out.println("Iniciando SGDC...");
        try {
    InicializadorBaseDatos.crearTabla();
    System.out.println("Tabla de pedidos creada o verificada.");
} catch (SQLException e) {
    JOptionPane.showMessageDialog(
            null,
            "No fue posible inicializar la base de datos:\n" + e.getMessage(),
            "Error de base de datos",
            JOptionPane.ERROR_MESSAGE
    );
    return;
}

        try (Connection conexion = ConexionSQLite.conectar()) {

            System.out.println("Conexión con SQLite establecida.");

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "No fue posible establecer la conexión con la base de datos:\n"
                    + e.getMessage(),
                    "Error de conexión",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        SwingUtilities.invokeLater(() -> {
            PedidoDAOSQLite repositorio = new PedidoDAOSQLite();

            ServicioCafeteria servicio =
                    new ServicioCafeteria(repositorio);

            VentanaCafeteria ventana =
                    new VentanaCafeteria(servicio);

            ventana.setVisible(true);
        });
    }
}