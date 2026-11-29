// Interfaz Descontable
// Define el método para aplicar un descuento a un producto.
// Cada subclase pone su propio tope máximo de descuento, por eso el
// método se implementa distinto en cada una (polimorfismo).
// Autor: Zen Alejandro Tovar Cruz
// Materia: Programación Orientada a Objetos
// Actividad formativa 4: Sistema de Gestión de Inventarios

public interface Descontable {

    // Aplica un descuento de un porcentaje al precio base y devuelve
    // el nuevo precio base. Si el porcentaje pasa el tope de la
    // subclase, se aplica el tope y se avisa.
    double aplicarDescuento(double porcentaje);
}
