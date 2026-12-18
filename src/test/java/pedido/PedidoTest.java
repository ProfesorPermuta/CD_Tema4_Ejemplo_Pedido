package pedido;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {


    private Pedido pedido;

    @BeforeEach
    void setUp() {
        pedido = new Pedido();
        pedido.anadirLinea("teclado", 2, 20.0);
        pedido.anadirLinea("ratón", 1, 10.0);
    }

    @Test
    @DisplayName("P01: getTotal - Caso normal - Sumar el importe de todas las líneas")
    void p01_totalConDosLineas() {
        // Arrange
        double esperado = 50.0;

        // Act
        double resultado = pedido.getTotal();

        // Assert
        assertEquals(esperado, resultado, 0.001, "El total debe ser 50.0");
    }

    @Test
    @DisplayName("P02: anadirLinea - Caso normal - Añadir un producto nuevo al final")
    void p02_anadirProducto() {
        // Arrange
        List<String> esperados = List.of("teclado", "ratón", "monitor");

        // Act
        pedido.anadirLinea("monitor", 1, 100.0);

        // Assert
        assertIterableEquals(esperados, pedido.getProductos(), "Debe añadirse el monitor al final");
    }

    @Test
    @DisplayName("P03: buscarLinea - Caso normal - Encontrar la línea de un producto")
    void p03_buscarExistente() {
        // Arrange
        String producto = "teclado";

        // Act
        LineaPedido linea = pedido.buscarLinea(producto);

        // Assert
        assertNotNull(linea, "Debe encontrar la línea del teclado");
        assertAll("línea del teclado",
                () -> assertEquals(2, linea.getUnidades(), "Deben ser 2 unidades"),
                () -> assertEquals(40.0, linea.getSubtotal(), 0.001, "El subtotal debe ser 40.0"));
    }

    @Test
    @DisplayName("P04: buscarLinea - Caso de error - Devolver null si el producto no está")
    void p04_buscarInexistente() {
        // Arrange
        String producto = "monitor";

        // Act
        LineaPedido linea = pedido.buscarLinea(producto);

        // Assert
        assertNull(linea, "No debe encontrar un producto que no está");
    }

    @Test
    @DisplayName("P05: anadirLinea - Valor límite - Rechazar una línea con cero unidades")
    void p05_ceroUnidades() {
        // Arrange
        List<String> esperados = List.of("teclado", "ratón");

        // Act
        Executable accion = () -> pedido.anadirLinea("monitor", 0, 100.0);

        // Assert
        assertThrows(IllegalArgumentException.class, accion, "Cero unidades debe rechazarse");
        assertIterableEquals(esperados, pedido.getProductos(), "Las líneas no deben cambiar");
    }
}
