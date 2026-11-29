// Programa principal
// Aquí se crean objetos de las tres subclases (Electrónico, Alimento y
// Ropa), se agregan al gestor y se demuestra el polimorfismo: el mismo
// método (mostrarInfo, calcularPrecioFinal, vender) se comporta distinto
// según el tipo de objeto que lo recibe.
// Al final se corren pruebas que comparan el resultado obtenido con el
// esperado, para comprobar que el polimorfismo funciona.
// Autor: Zen Alejandro Tovar Cruz
// Materia: Programación Orientada a Objetos
// Actividad formativa 4: Sistema de Gestión de Inventarios
// Para compilar: javac -encoding UTF-8 src/*.java -d out
// Para correr:   java -cp out MainInventario

public class MainInventario {

    // Prueba sencilla: compara un valor esperado con el obtenido y
    // dice si pasó o no. Sirve para comprobar que el polimorfismo
    // calcula bien en cada subclase.
    public static void verificar(String nombre, double esperado, double obtenido) {
        if (Math.abs(esperado - obtenido) < 0.01) {
            System.out.println("PRUEBA OK: " + nombre
                    + " (esperado " + esperado + ", obtenido " + obtenido + ")");
        } else {
            System.out.println("PRUEBA ERROR: " + nombre
                    + " (esperado " + esperado + ", obtenido " + obtenido + ")");
        }
    }

    public static void main(String[] args) {
        // Se crea el gestor (el objeto que administra el inventario)
        GestorInventario gestor = new GestorInventario();

        // Instanciación de objetos de las subclases. Aunque son de
        // tipos distintos, todos son Producto, así que el gestor los
        // acepta en la misma lista (polimorfismo).
        Electronico laptop = new Electronico(1, "Laptop Lenovo",
                12000, 5, 12, 110);
        Alimento cafe = new Alimento(2, "Café molido 500 g",
                180, 20, "2026-12-15", 3);
        Ropa playera = new Ropa(3, "Playera básica",
                350, 10, "M", "Algodón", 0.10);

        // Se agregan los productos al inventario
        gestor.agregarProducto(laptop);
        gestor.agregarProducto(cafe);
        gestor.agregarProducto(playera);

        // El mismo método mostrarInfo() muestra datos distintos en
        // cada producto: garantía y voltaje en el electrónico, fecha
        // de caducidad en el alimento y talla en la ropa.
        System.out.println();
        gestor.mostrarInventario();

        // Valor total del inventario antes de vender
        System.out.println("Valor total del inventario: $"
                + gestor.calcularValorTotal());

        // Ventas: el mismo método vender() funciona en los tres tipos,
        // pero cada uno cobra su propio precio final.
        System.out.println();
        System.out.println("=== Ventas ===");
        gestor.venderProducto(1, 2);   // 2 laptops
        gestor.venderProducto(2, 5);   // 5 cafés
        gestor.venderProducto(3, 1);   // 1 playera

        // Se muestra el inventario después de las ventas
        System.out.println();
        gestor.mostrarInventario();
        System.out.println("Valor total del inventario: $"
                + gestor.calcularValorTotal());

        // Descuento extra a la playera (10% sobre su precio base)
        System.out.println();
        System.out.println("=== Descuento a la playera (10%) ===");
        playera.aplicarDescuento(10);
        playera.mostrarInfo();
        System.out.println("Valor total del inventario: $"
                + gestor.calcularValorTotal());

        // ---- Pruebas del polimorfismo ----
        System.out.println();
        System.out.println("=== Pruebas ===");
        // Precio final de cada tipo (cada uno con su propia regla):
        // laptop 12000 * 1.16 (IVA) = 13920
        verificar("Precio final laptop", 13920.0, laptop.calcularPrecioFinal());
        // café 180 * 0.70 (30% por caducar en 3 días) = 126
        verificar("Precio final café", 126.0, cafe.calcularPrecioFinal());
        // playera: 350 con 10% de descuento = 315, y luego 10% extra
        // sobre el precio base (315) con 10% de temporada = 283.50
        verificar("Precio final playera", 283.50, playera.calcularPrecioFinal());
        // Stock después de las ventas: laptop 5-2=3, café 20-5=15,
        // playera 10-1=9
        verificar("Stock laptop", 3, laptop.getStock());
        verificar("Stock café", 15, cafe.getStock());
        verificar("Stock playera", 9, playera.getStock());
        // Valor total después del descuento:
        // 13920*3 + 126*15 + 283.50*9 = 41760 + 1890 + 2551.50 = 46201.50
        verificar("Valor total", 46201.50, gestor.calcularValorTotal());

        // Prueba de error: vender más unidades de las que hay en stock.
        // No debe vender nada ni cambiar el stock.
        System.out.println();
        System.out.println("=== Prueba de error: vender 10 laptops (solo hay 3) ===");
        double cobrado = gestor.venderProducto(1, 10);
        verificar("Cobro por venta imposible", 0, cobrado);
        verificar("Stock laptop sin cambio", 3, laptop.getStock());

        // Prueba de error: buscar un ID que no existe
        System.out.println();
        System.out.println("=== Prueba de error: buscar ID 999 ===");
        Producto noExiste = gestor.buscarPorId(999);
        if (noExiste == null) {
            System.out.println("PRUEBA OK: buscar ID 999 devolvió null.");
        } else {
            System.out.println("PRUEBA ERROR: buscar ID 999 no devolvió null.");
        }

        // Prueba de eliminar un producto
        System.out.println();
        System.out.println("=== Prueba: eliminar el café (ID 2) ===");
        gestor.eliminarProducto(2);
        verificar("Productos restantes", 2, gestor.contarProductos());
        gestor.mostrarInventario();
    }
}
