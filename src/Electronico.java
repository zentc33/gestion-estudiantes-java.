// Clase Electrónico
// Subclase de Producto: hereda id, nombre, precioBase y stock, y agrega
// sus propios atributos (garantía y voltaje).
// Implementa Vendible y Descontable: se puede vender y se le puede
// aplicar descuento, con sus propias reglas.
// Autor: Zen Alejandro Tovar Cruz
// Materia: Programación Orientada a Objetos
// Actividad formativa 4: Sistema de Gestión de Inventarios

public class Electronico extends Producto implements Vendible, Descontable {

    // Atributos propios del producto electrónico
    private int garantiaMeses;
    private int voltaje;

    // Constructor: llama al constructor de Producto con super(...) y
    // luego guarda los datos propios de esta subclase.
    public Electronico(int id, String nombre, double precioBase, int stock,
            int garantiaMeses, int voltaje) {
        super(id, nombre, precioBase, stock);
        this.garantiaMeses = garantiaMeses;
        this.voltaje = voltaje;
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public int getVoltaje() {
        return voltaje;
    }

    // Método abstracto implementado: el precio final de un electrónico
    // es el precio base más el IVA del 16%.
    // Se redondea a 2 decimales porque es dinero (así no salen
    // valores como 13919.999999999998, que es como Java guarda 13920).
    @Override
    public double calcularPrecioFinal() {
        return Math.round(getPrecioBase() * 1.16 * 100) / 100.0;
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

    // Método de la interfaz Descontable: en electrónicos el descuento
    // máximo es del 20%. Si piden más, se aplica el 20% y se avisa.
    @Override
    public double aplicarDescuento(double porcentaje) {
        double tope = 20.0;
        if (porcentaje > tope) {
            System.out.println("En electrónicos el descuento máximo es "
                    + tope + "%. Se aplica el tope.");
            porcentaje = tope;
        }
        double nuevoPrecio = Math.round(getPrecioBase()
                * (1 - porcentaje / 100) * 100) / 100.0;
        setPrecioBase(nuevoPrecio);
        return nuevoPrecio;
    }

    // mostrarInfo() sobrescrito: primero muestra los datos comunes
    // (con super) y luego los propios del electrónico.
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Garantía: " + garantiaMeses + " meses");
        System.out.println("Voltaje: " + voltaje + " V");
    }
}
