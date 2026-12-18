package pedido;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private final List<LineaPedido> lineas = new ArrayList<>();

    public void anadirLinea(String producto, int unidades, double precio) {
        lineas.add(new LineaPedido(producto, unidades, precio));
    }

    public double getTotal() {
        double total = 0;
        for (LineaPedido linea : lineas) {
            total += linea.getSubtotal();
        }
        return total;
    }

    public List<String> getProductos() {
        return lineas.stream().map(LineaPedido::getProducto).toList();
    }

    public LineaPedido buscarLinea(String producto) {
        for (LineaPedido linea : lineas) {
            if (linea.getProducto().equals(producto)) {
                return linea;
            }
        }
        return null;
    }
}
