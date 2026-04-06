package src.controlador;

import javax.swing.*;

import src.controlador.modelo.*;
import src.controlador.vista.Ventana;

public class Controlador {

    private Ventana vista;

    public Controlador(Ventana vista) {
        this.vista = vista;

        vista.btnCompra.addActionListener(e -> realizarCompra());
        vista.btnMostrar.addActionListener(e -> mostrarDatos());
        vista.btnLimpiar.addActionListener(e -> limpiar());
    }

    private void realizarCompra() {
        try {
            Usuario u = obtenerUsuario();
            Compra c = obtenerCompra();

            double total = c.calcularTotal();
            double descuento = c.calcularDescuento(u.getTipo());
            double totalFinal = total - descuento;

            String mensaje = "<html>Cliente: " + u.getNombreCompleto() +
                    "<br>Tipo: " + u.getTipo() +
                    "<br>Total: $" + total;

            if (descuento == 0) {
                mensaje += "<br>No se le realiza descuento";
            } else {
                mensaje += "<br>Descuento: $" + descuento;
            }

            mensaje += "<br>Total a pagar: $" + totalFinal + "</html>";

            vista.lblResultado.setText(mensaje);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en los datos");
        }
    }

    private void mostrarDatos() {
        if (vista.txtNombre.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Campos vacíos");
            return;
        }

        String datos = "Nombre: " + vista.txtNombre.getText() +
                "\nApellido: " + vista.txtApellido.getText() +
                "\nEdad: " + vista.txtEdad.getText() +
                "\nTeléfono: " + vista.txtTelefono.getText() +
                "\nTipo: " + vista.cbTipo.getSelectedItem();

        JOptionPane.showMessageDialog(null, datos);
    }

    private void limpiar() {
        vista.txtNombre.setText("");
        vista.txtApellido.setText("");
        vista.txtEdad.setText("");
        vista.txtTelefono.setText("");
        vista.txtProducto.setText("");
        vista.txtValor.setText("");
        vista.txtCantidad.setText("");
        vista.cbTipo.setSelectedIndex(0);
        vista.lblResultado.setText("");
    }

    private Usuario obtenerUsuario() {
        return new Usuario(
                vista.txtNombre.getText(),
                vista.txtApellido.getText(),
                Integer.parseInt(vista.txtEdad.getText()),
                vista.txtTelefono.getText(),
                (String) vista.cbTipo.getSelectedItem()
        );
    }

    private Compra obtenerCompra() {
        return new Compra(
                vista.txtProducto.getText(),
                Double.parseDouble(vista.txtValor.getText()),
                Integer.parseInt(vista.txtCantidad.getText())
        );
    }
}