# Diseño de las pruebas: 03-pedido

**P01**: getTotal - Caso normal - Sumar el importe de todas las líneas

**Valores Entrada:**
- Parametros entrada: ninguno
- Estado inicial: `lineas`: teclado (2 x 20.0) y ratón (1 x 10.0)

**Valores salida**
- Retorno esperado: `50.0`
- Estado final: sin cambios
- Excepción lanzada: ninguna

---

**P02**: anadirLinea - Caso normal - Añadir un producto nuevo al final

**Valores Entrada:**
- Parametros entrada: `producto = "monitor"`, `unidades = 1`, `precio = 100.0`
- Estado inicial: `lineas`: teclado (2 x 20.0) y ratón (1 x 10.0)

**Valores salida**
- Retorno esperado: ninguno (el método es `void`)
- Estado final: productos: teclado, ratón, monitor
- Excepción lanzada: ninguna

---

**P03**: buscarLinea - Caso normal - Encontrar la línea de un producto

**Valores Entrada:**
- Parametros entrada: `producto = "teclado"`
- Estado inicial: `lineas`: teclado (2 x 20.0) y ratón (1 x 10.0)

**Valores salida**
- Retorno esperado: la línea con 2 unidades y subtotal `40.0`
- Estado final: sin cambios
- Excepción lanzada: ninguna

---

**P04**: buscarLinea - Caso de error - Devolver null si el producto no está

**Valores Entrada:**
- Parametros entrada: `producto = "monitor"`
- Estado inicial: `lineas`: teclado (2 x 20.0) y ratón (1 x 10.0)

**Valores salida**
- Retorno esperado: `null`
- Estado final: sin cambios
- Excepción lanzada: ninguna

---

**P05**: anadirLinea - Valor límite - Rechazar una línea con cero unidades

**Valores Entrada:**
- Parametros entrada: `producto = "monitor"`, `unidades = 0`, `precio = 100.0`
- Estado inicial: `lineas`: teclado (2 x 20.0) y ratón (1 x 10.0)

**Valores salida**
- Retorno esperado: ninguno (se lanza una excepción)
- Estado final: sin cambios (2 líneas)
- Excepción lanzada: `IllegalArgumentException`
