// Clase Alimento
// Subclase de Producto: hereda id, nombre, precioBase y stock, y agrega
// sus propios atributos (fecha de caducidad y días que faltan para caducar).
// Implementa Vendible y Descontable: se puede vender y se le puede
// aplicar descuento, con sus propias reglas.
// Autor: Zen Alejandro Tovar Cruz
// Materia: Programación Orientada a Objetos
// Actividad formativa 4: Sistema de Gestión de Inventarios

public class Alimento extends Producto implements Vendible, Descontable {

    // Atributos propios del alimento
    private String fechaCaducidad;
    private int diasParaCaducar;

    // Constructor: llama al constructor de Producto con super(...) y
    // luego guarda los datos propios de esta subclase.
    public Alimento(int id, String nombre, double precioBase, int stock,
            String fechaCaducidad, int diasParaCaducar) {
        super(id, nombre, precioBase, stock);
        this.fechaCaducidad = fechaCaducidad;
        this.diasParaCaducar = diasParaCaducar;
    }

    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    public int getDiasParaCaducar() {
        return diasParaCaducar;
    }

    // Método abstracto implementado: si al alimento le quedan 5 días o
    // menos para caducar, se vende con 30% de descuento para que no se
    // desperdicie. Si no, se vende a precio base.
    // Se redondea a 2 decimales porque es dinero.
    @Override
    public double calcularPrecioFinal() {
        if (diasParaCaducar <= 5) {
            return Math.round(getPrecioBase() * 0.70 * 100) / 100.0;
        }
        return Math.round(getPrecioBase() * 100) / 100.0;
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

    // Método de la interfaz Descontable: en alimentos el descuento
    // máximo es del 15%. Si piden más, se aplica el 15% y se avisa.
    @Override
    public double aplicarDescuento(double porcentaje) {
        double tope = 15.0;
        if (porcentaje > tope) {
            System.out.println("En alimentos el descuento máximo es "
                    + tope + "%. Se aplica el tope.");
            porcentaje = tope;
        }
        double nuevoPrecio = Math.round(getPrecioBase()
                * (1 - porcentaje / 100) * 100) / 100.0;
        setPrecioBase(nuevoPrecio);
        return nuevoPrecio;
    }

    // mostrarInfo() sobrescrito: primero muestra los datos comunes
    // (con super) y luego los propios del alimento.
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Caduca: " + fechaCaducidad
                + " (faltan " + diasParaCaducar + " días)");
    }
}
