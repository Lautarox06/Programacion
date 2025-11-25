package SistemaUniversal.Interfaces;

/**
 * 📘 TEORÍA DE INTERFACES:
 * - Definen un "contrato" (qué hacer), no "cómo hacerlo".
 * - Todos los métodos son 'public abstract' implícitamente (antes de Java 8).
 * - Las variables son siempre 'public static final' (constantes).
 * * 🧠 INTERFAZ FUNCIONAL:
 * - Tiene UN SOLO método abstracto.
 * - Permite usar expresiones Lambda (flecha ->).
 */
@FunctionalInterface // Buena práctica, valida que solo haya un método abstracto
public interface Calculable {

    // Método único para usar con Lambda: (base, cantidad) -> resultado
    double calcular(double precioBase, int cantidad);
}