package src.controlador.vista;
import javax.swing.*;
import java.awt.*;

public class Ventana extends JFrame {

    public JTextField txtNombre, txtApellido, txtEdad, txtTelefono;
    public JTextField txtProducto, txtValor, txtCantidad;
    public JComboBox<String> cbTipo;

    public JButton btnCompra, btnMostrar, btnLimpiar;

    public JLabel lblResultado;

    public Ventana() {
        setTitle("DON APARATO");
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(12, 2));

        add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        add(txtNombre);

        add(new JLabel("Apellido:"));
        txtApellido = new JTextField();
        add(txtApellido);

        add(new JLabel("Edad:"));
        txtEdad = new JTextField();
        add(txtEdad);

        add(new JLabel("Teléfono:"));
        txtTelefono = new JTextField();
        add(txtTelefono);

        add(new JLabel("Tipo (A, B, C):"));
        cbTipo = new JComboBox<>(new String[]{"", "A", "B", "C"});
        add(cbTipo);

        add(new JLabel("Producto:"));
        txtProducto = new JTextField();
        add(txtProducto);

        add(new JLabel("Valor Unitario:"));
        txtValor = new JTextField();
        add(txtValor);

        add(new JLabel("Cantidad:"));
        txtCantidad = new JTextField();
        add(txtCantidad);

        btnCompra = new JButton("Realizar Compra");
        btnMostrar = new JButton("Mostrar Datos");
        btnLimpiar = new JButton("Limpiar");

        add(btnCompra);
        add(btnMostrar);
        add(btnLimpiar);

        lblResultado = new JLabel("");
        add(lblResultado);

        setVisible(true);
    }
}
