// Clase Ropa
// Subclase de Producto: hereda id, nombre, precioBase y stock, y agrega
// sus propios atributos (talla, material y descuento de temporada).
// Implementa Vendible y Descontable: se puede vender y se le puede
// aplicar descuento, con sus propias reglas.
// Autor: Zen Alejandro Tovar Cruz
// Materia: Programación Orientada a Objetos
// Actividad formativa 4: Sistema de Gestión de Inventarios

public class Ropa extends Producto implements Vendible, Descontable {

    // Atributos propios de la prenda
    private String talla;
    private String material;
    private double descuentoTemporada;

    // Constructor: llama al constructor de Producto con super(...) y
    // luego guarda los datos propios de esta subclase.
    // descuentoTemporada es un número entre 0 y 1 (0.10 = 10%).
    public Ropa(int id, String nombre, double precioBase, int stock,
            String talla, String material, double descuentoTemporada) {
        super(id, nombre, precioBase, stock);
        this.talla = talla;
        this.material = material;
        this.descuentoTemporada = descuentoTemporada;
    }

    public String getTalla() {
        return talla;
    }

    public String getMaterial() {
        return material;
    }

    public double getDescuentoTemporada() {
        return descuentoTemporada;
    }

    // Método abstracto implementado: el precio final de la ropa es el
    // precio base menos su descuento de temporada.
    // Se redondea a 2 decimales porque es dinero.
    @Override
    public double calcularPrecioFinal() {
        return Math.round(getPrecioBase() * (1 - descuentoTemporada) * 100) / 100.0;
    }

    // Método de la interfaz Vendible: vende si hay stock y cobra el
    // precio final por cada unidad. Si no hay stock, no vende nada.
    @Override
    public double vender(int cantidad) {
        if (reducirStock(cantidad)) {
            double total = calcularPrecioFinal() * cantidad;
            System.out.println("Venta: " + cantidad + " x " + getNombre()
                    + " = $" + total);
            return total;
        }
        return 0;
    }

    // Método de la interfaz Vendible: total de N unidades sin vender.
    @Override
    public double calcularTotal(int cantidad) {
        return calcularPrecioFinal() * cantidad;
    }

    // Método de la interfaz Descontable: en ropa el descuento máximo
    // es del 25%. Si piden más, se aplica el 25% y se avisa.
    @Override
    public double aplicarDescuento(double porcentaje) {
        double tope = 25.0;
        if (porcentaje > tope) {
            System.out.println("En ropa el descuento máximo es "
                    + tope + "%. Se aplica el tope.");
            porcentaje = tope;
        }
        double nuevoPrecio = Math.round(getPrecioBase()
                * (1 - porcentaje / 100) * 100) / 100.0;
        setPrecioBase(nuevoPrecio);
        return nuevoPrecio;
    }

    // mostrarInfo() sobrescrito: primero muestra los datos comunes
    // (con super) y luego los propios de la prenda.
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Talla: " + talla);
        System.out.println("Material: " + material);
        System.out.println("Descuento de temporada: "
                + (descuentoTemporada * 100) + "%");
    }
}
