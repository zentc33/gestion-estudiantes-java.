# Gestión de Estudiantes en Java

Aplicación simple en Java para la Actividad formativa 2: Desarrollo de una
Aplicación Simple en Línea.

## ¿Qué hace?

Guarda estudiantes en una lista y permite agregarlos, buscarlos por
matrícula, eliminarlos, ver sus datos y calcular el promedio general del
grupo.

## Clases

- **Estudiante**: tiene matrícula, nombre, carrera y promedio. Tiene
  constructor, getters y setters, y los métodos `estaAprobado()` y
  `mostrarDatos()`.
- **GestorEstudiantes**: guarda la lista de estudiantes (ArrayList) y tiene
  los métodos `agregarEstudiante()`, `buscarPorMatricula()`,
  `eliminarEstudiante()`, `mostrarTodos()`, `promedioGeneral()` y
  `contarAprobados()`.
- **Main**: programa principal. Crea 3 estudiantes, los agrega al gestor y
  prueba los métodos.

## Actividad formativa 4: Sistema de Gestión de Inventarios

Sistema de inventarios con polimorfismo, en la rama `inventario`:

- **Producto** es una clase abstracta: tiene id, nombre, precioBase y
  stock, con getters, setters, `mostrarInfo()`, `agregarStock()` y
  `reducirStock()`. No se puede instanciar directamente. Define el
  método abstracto `calcularPrecioFinal()`, que cada subclase
  implementa a su manera.
- **Vendible** es una interfaz: define `vender(int cantidad)` y
  `calcularTotal(int cantidad)`. **Descontable** es otra interfaz:
  define `aplicarDescuento(double porcentaje)`.
- **Electronico** hereda de Producto e implementa Vendible y
  Descontable. Agrega `garantiaMeses` y `voltaje`. Su precio final es
  el precio base más el IVA del 16%. Su descuento máximo es del 20%.
- **Alimento** hereda de Producto e implementa Vendible y Descontable.
  Agrega `fechaCaducidad` y `diasParaCaducar`. Si le quedan 5 días o
  menos para caducar, se vende con 30% de descuento. Su descuento
  máximo es del 15%.
- **Ropa** hereda de Producto e implementa Vendible y Descontable.
  Agrega `talla`, `material` y `descuentoTemporada`. Su precio final es
  el precio base menos el descuento de temporada. Su descuento máximo
  es del 25%.
- **GestorInventario** guarda los productos en un `ArrayList<Producto>`
  y tiene `agregarProducto()`, `buscarPorId()`, `eliminarProducto()`,
  `mostrarInventario()`, `calcularValorTotal()`, `venderProducto()` y
  `contarProductos()`. La lista es de tipo Producto, así que guarda
  electrónicos, alimentos y ropa juntos, y al recorrerla cada uno
  responde con su propia versión de los métodos (polimorfismo).
- **MainInventario** es el programa principal: crea una laptop, un café
  y una playera, los agrega al gestor, vende unidades, aplica un
  descuento y corre 11 pruebas que comparan el resultado obtenido con
  el esperado (precios finales, stock, valor total y casos de error).

## Cómo compilar y correr

Necesitas Java (JDK 17 o mayor) y un IDE como IntelliJ IDEA, Eclipse o
NetBeans. Desde la terminal, en la carpeta del proyecto:

```bash
javac -encoding UTF-8 src/*.java -d out
java -cp out Main
```

Para el sistema de inventarios (Actividad formativa 4):

```bash
java -cp out MainInventario
```

(El `-encoding UTF-8` es para que los acentos de los comentarios y los
nombres se compilen bien. En el IDE no hace falta, porque IntelliJ, Eclipse
y NetBeans ya usan UTF-8 por defecto.)

## Autor

Zen Alejandro Tovar Cruz — Ing. en Desarrollo de Software, Universidad
Ciudadana de Nuevo León.
