// Interfaz Vendible
// Una interfaz define métodos que una clase SE COMPROMETE a implementar,
// pero sin decir cómo: cada clase que la implementa decide el código.
// Cualquier producto que se pueda vender implementa esta interfaz.
// Autor: Zen Alejandro Tovar Cruz
// Materia: Programación Orientada a Objetos
// Actividad formativa 4: Sistema de Gestión de Inventarios

public interface Vendible {

    // Vende una cantidad de unidades: revisa el stock, lo reduce y
    // devuelve el total a cobrar. Si no hay stock, devuelve 0.
    double vender(int cantidad);

    // Calcula cuánto cuestan N unidades a precio final, sin venderlas
    // (no toca el stock, solo es un cálculo).
    double calcularTotal(int cantidad);
}
