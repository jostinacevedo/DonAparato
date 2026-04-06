package src.controlador.modelo;

public class Compra {
    private String producto;
    private double valorUnitario;
    private int cantidad;

    public Compra(String producto, double valorUnitario, int cantidad) {
        this.producto = producto;
        this.valorUnitario = valorUnitario;
        this.cantidad = cantidad;
    }

    public double calcularTotal() {
        return valorUnitario * cantidad;

    }

    public String getProducto() {
        return producto;
    }

    public double calcularDescuento(String tipo) {
        double total = calcularTotal();

        switch (tipo.toUpperCase()) {
            case "A":
                return total * 0.40;
            case "B":
                return total * 0.20;
            case "C":
                return total * 0.10;
            default:
                return 0;
        }
    }
}
