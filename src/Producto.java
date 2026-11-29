// Clase abstracta Producto
// Es la clase base de todos los productos del inventario.
// Una clase abstracta NO se puede instanciar directamente: solo sirve
// como molde para sus subclases (Electrónico, Alimento y Ropa).
// Aquí van los atributos y métodos comunes a todos los productos.
// Autor: Zen Alejandro Tovar Cruz
// Materia: Programación Orientada a Objetos
// Actividad formativa 4: Sistema de Gestión de Inventarios

public abstract class Producto {

    // Atributos comunes a todos los productos (privados, con getters y setters)
    private int id;
    private String nombre;
    private double precioBase;
    private int stock;

    // Constructor: crea un producto con sus datos básicos.
    // Las subclases lo llaman con super(...) en su propio constructor.
    public Producto(int id, String nombre, double precioBase, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.stock = stock;
    }

    // Getters: leen los atributos
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public int getStock() {
        return stock;
    }

    // Setters: cambian los atributos con validación
    // (el precio y el stock no pueden ser negativos)
    public void setPrecioBase(double precioBase) {
        if (precioBase >= 0) {
            this.precioBase = precioBase;
        } else {
            System.out.println("El precio no puede ser negativo.");
        }
    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("El stock no puede ser negativo.");
        }
    }

    // Método abstracto: cada subclase DEBE implementarlo a su manera.
    // Aquí está el polimorfismo: el precio final se calcula distinto
    // según el tipo de producto (IVA en Electrónico, descuento por
    // caducidad en Alimento, descuento de temporada en Ropa).
    public abstract double calcularPrecioFinal();

    // Método concreto: muestra los datos comunes del producto.
    // Llama a calcularPrecioFinal(), que es distinto en cada subclase,
    // así que la misma llamada muestra un precio diferente según el tipo.
    public void mostrarInfo() {
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio base: $" + precioBase);
        System.out.println("Precio final: $" + calcularPrecioFinal());
        System.out.println("Stock: " + stock + " unidades");
    }

    // Método concreto: agrega unidades al stock
    public void agregarStock(int cantidad) {
        if (cantidad > 0) {
            stock += cantidad;
        } else {
            System.out.println("La cantidad debe ser mayor que cero.");
        }
    }

    // Método concreto: quita unidades del stock si hay suficientes.
    // Devuelve true si se pudo reducir y false si no hay stock.
    public boolean reducirStock(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor que cero.");
            return false;
        }
        if (cantidad > stock) {
            System.out.println("No hay suficiente stock de " + nombre
                    + " (quedan " + stock + ").");
            return false;
        }
        stock -= cantidad;
        return true;
    }
}
