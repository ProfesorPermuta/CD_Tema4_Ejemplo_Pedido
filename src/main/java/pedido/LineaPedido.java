package pedido;

public class LineaPedido {
    private final String producto;
    private final int unidades;
    private final double precio;

    public LineaPedido(String producto, int unidades, double precio) {
        if (unidades <= 0) {
            throw new IllegalArgumentException("Las unidades deben ser positivas");
        }
        this.producto = producto;
        this.unidades = unidades;
        this.precio = precio;
    }

    public String getProducto() {
        return producto;
    }

    public int getUnidades() {
        return unidades;
    }

    public double getSubtotal() {
        return unidades * precio;
    }
}
