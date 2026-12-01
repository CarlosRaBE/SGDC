package com.sgdc.vista;

import com.sgdc.modelo.Pedido;
import com.sgdc.modelo.PedidoComboCafeteria;
import com.sgdc.modelo.PedidoConsumoLocal;
import com.sgdc.modelo.PedidoParaLlevar;
import com.sgdc.servicio.ServicioCafeteria;

import javax.swing.*;
import java.awt.*;

public class VentanaCafeteria extends JFrame {

    private final JTextField txtCodigo = new JTextField(15);
    private final JTextField txtCliente = new JTextField(15);
    private final JTextField txtCantidad = new JTextField(15);
    private final JTextField txtMonto = new JTextField(15);

    private final JComboBox<String> cmbModalidad =
            new JComboBox<>(new String[]{
                "Consumo local",
                "Para llevar",
                "Combo cafetería"
            });

    private final JTextArea areaResultado = new JTextArea(10, 35);

    private final ServicioCafeteria servicio;

    public VentanaCafeteria(ServicioCafeteria servicio) {
        this.servicio = servicio;

        setTitle("SGDC - Sistema de Gestión de Descuentos de Cafetería");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(550, 550);
        setLocationRelativeTo(null);

        construirInterfaz();
    }

    private void construirInterfaz() {

        JPanel formulario = new JPanel(new GridLayout(0, 2, 8, 8));
        formulario.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        formulario.add(new JLabel("Código del pedido:"));
        formulario.add(txtCodigo);

        formulario.add(new JLabel("Nombre del cliente:"));
        formulario.add(txtCliente);

        formulario.add(new JLabel("Cantidad:"));
        formulario.add(txtCantidad);

        formulario.add(new JLabel("Monto base ($):"));
        formulario.add(txtMonto);

        formulario.add(new JLabel("Modalidad:"));
        formulario.add(cmbModalidad);

        JButton btnRegistrar = new JButton("Registrar pedido");
        formulario.add(btnRegistrar);

        JButton btnLimpiar = new JButton("Limpiar");
        formulario.add(btnLimpiar);

        areaResultado.setEditable(false);
        areaResultado.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane desplazamiento = new JScrollPane(areaResultado);
        desplazamiento.setBorder(
                BorderFactory.createTitledBorder("Resultado del pedido")
        );

        setLayout(new BorderLayout(10, 10));
        add(formulario, BorderLayout.NORTH);
        add(desplazamiento, BorderLayout.CENTER);

        btnRegistrar.addActionListener(e -> registrarPedido());
        btnLimpiar.addActionListener(e -> limpiarFormulario());
    }

    private void registrarPedido() {

        try {
            String codigo = txtCodigo.getText().trim();
            String cliente = txtCliente.getText().trim();
            int cantidad = Integer.parseInt(txtCantidad.getText().trim());
            double monto = Double.parseDouble(
                    txtMonto.getText().trim().replace(",", ".")
            );

            String modalidad = (String) cmbModalidad.getSelectedItem();

            Pedido pedido;

            switch (modalidad) {
                case "Consumo local" ->
                    pedido = new PedidoConsumoLocal(
                            codigo, cliente, cantidad, monto
                    );

                case "Para llevar" ->
                    pedido = new PedidoParaLlevar(
                            codigo, cliente, cantidad, monto
                    );

                case "Combo cafetería" ->
                    pedido = new PedidoComboCafeteria(
                            codigo, cliente, cantidad, monto
                    );

                default ->
                    throw new IllegalArgumentException(
                            "Seleccione una modalidad válida."
                    );
            }

            areaResultado.setText(servicio.procesarPedido(pedido));

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "La cantidad debe ser un número entero y el monto debe ser numérico.",
                    "Datos incorrectos",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Validación",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void limpiarFormulario() {
        txtCodigo.setText("");
        txtCliente.setText("");
        txtCantidad.setText("");
        txtMonto.setText("");
        cmbModalidad.setSelectedIndex(0);
        areaResultado.setText("");
        txtCodigo.requestFocus();
    }
}