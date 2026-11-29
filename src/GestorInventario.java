// Clase GestorInventario
// Administra la lista de productos del inventario.
// Aquí se ve el polimorfismo en acción: la lista es de tipo Producto
// (la clase abstracta), pero guarda objetos Electrónico, Alimento y
// Ropa. Cuando se recorre la lista y se llama a mostrarInfo() o a
// calcularPrecioFinal(), cada objeto responde con SU propia versión
// del método, sin que el gestor tenga que preguntar de qué tipo es.
// Autor: Zen Alejandro Tovar Cruz
// Materia: Programación Orientada a Objetos
// Actividad formativa 4: Sistema de Gestión de Inventarios

import java.util.ArrayList;

public class GestorInventario {

    // La lista guarda Producto, así que acepta cualquier subclase.
    private ArrayList<Producto> productos;

    public GestorInventario() {
        productos = new ArrayList<Producto>();
    }

    // Agrega un producto al inventario (de cualquier subclase)
    public void agregarProducto(Producto producto) {
        productos.add(producto);
        System.out.println("Agregado: " + producto.getNombre()
                + " (ID " + producto.getId() + ")");
    }

    // Busca un producto por su ID. Devuelve el producto o null si no existe.
    public Producto buscarPorId(int id) {
        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    // Elimina un producto por su ID. Devuelve true si lo encontró.
    public boolean eliminarProducto(int id) {
        Producto p = buscarPorId(id);
        if (p != null) {
            productos.remove(p);
            System.out.println("Eliminado: " + p.getNombre());
            return true;
        }
        System.out.println("No existe un producto con ID " + id + ".");
        return false;
    }

    // Muestra todos los productos. Polimorfismo: la misma llamada
    // mostrarInfo() imprime datos distintos según la subclase.
    public void mostrarInventario() {
        System.out.println("=== INVENTARIO (" + productos.size()
                + " productos) ===");
        for (Producto p : productos) {
            p.mostrarInfo();
            System.out.println("--------------------");
        }
    }

    // Calcula el valor total del inventario: precio final de cada
    // producto por su stock. Polimorfismo: cada producto calcula su
    // propio precio final con su propia regla.
    public double calcularValorTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.calcularPrecioFinal() * p.getStock();
        }
        return total;
    }

    // Vende unidades de un producto por su ID. Primero verifica que el
    // producto sea Vendible (instanceof) y luego llama a su vender().
    public double venderProducto(int id, int cantidad) {
        Producto p = buscarPorId(id);
        if (p == null) {
            System.out.println("No existe un producto con ID " + id + ".");
            return 0;
        }
        if (p instanceof Vendible) {
            Vendible v = (Vendible) p;
            return v.vender(cantidad);
        }
        System.out.println("El producto " + p.getNombre()
                + " no se puede vender.");
        return 0;
    }

    // Cuenta cuántos productos hay en el inventario
    public int contarProductos() {
        return productos.size();
    }
}
