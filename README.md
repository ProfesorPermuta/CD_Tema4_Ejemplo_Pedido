# Tema 4 · Pedido con líneas

## Enunciado

```mermaid
classDiagram
    class Pedido {
        -lineas: List~LineaPedido~
        +anadirLinea(producto: String, unidades: int, precio: double): void
        +getTotal(): double
        +getProductos(): List~String~
        +buscarLinea(producto: String): LineaPedido
    }
    class LineaPedido {
        -producto: String
        -unidades: int
        -precio: double
        +getProducto(): String
        +getUnidades(): int
        +getSubtotal(): double
    }
    LineaPedido --* Pedido
```

- `anadirLinea` crea una línea y la añade al final. Con 0 unidades o menos lanza `IllegalArgumentException`.
- `getTotal` suma los subtotales (`unidades * precio`).
- `getProductos` devuelve los nombres en el orden en que se añadieron.
- `buscarLinea` devuelve la línea del producto, o `null` si no está.

Usa `@BeforeEach` para preparar el pedido. ¿Hace falta algún mock? Razona la respuesta.

## Qué se pide:

1. **Diseña** las pruebas por escrito con la plantilla: casos normales, valores límite y casos de error.
2. **Programa** la clase y sus tests con JUnit 5, siguiendo el formato AAA.
3. Pon `@DisplayName` en cada test y una **descripción** en cada assert.
4. **Ejecuta con cobertura** y revisa qué líneas y ramas quedan sin probar.

## Solución

- `diseno.md`: diseño escrito de las pruebas.
- `src/`: código y tests.

Intenta resolverlo antes de mirarla. Para ejecutar las pruebas (JDK 17 o superior):

```bash
mvn test
```
