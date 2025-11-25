package SistemaUniversal.Excepciones;

/**
 * 📘 TEORÍA DE EXCEPCIONES:
 * 1. CHECKED (Verificadas): Heredan de 'Exception'.
 * - El compilador TE OBLIGA a manejarlas (try-catch) o declararlas (throws).
 * - Ejemplo: IOException, y esta clase (ValidacionException).
 * * 2. UNCHECKED (No Verificadas): Heredan de 'RuntimeException'.
 * - No es obligatorio capturarlas. Ocurren por errores de programación.
 * - Ejemplo: NullPointerException, ArithmeticException, ArrayIndexOutOfBoundsException.
 * * 🔥 PREGUNTA DE EXAMEN:
 * Una excepción personalizada debe tener al menos dos constructores:
 * uno vacío y uno con mensaje.
 */
public class ValidacionException extends Exception { // 'extends Exception' la hace Verificada

    // Constructor con mensaje personalizado
    public ValidacionException(String mensaje) {
        super(mensaje);
    }

    // Constructor por defecto
    public ValidacionException() {
        super("Error de validación genérico.");
    }
}