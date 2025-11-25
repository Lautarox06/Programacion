package SistemaUniversal.Modelos;

import java.util.Objects;

/**
 * 📘 TEORÍA DE CLASES ABSTRACTAS:
 * - No se pueden instanciar (new EntidadBase() daría error).
 * - Sirven de plantilla para clases hijas.
 * - Pueden tener constructor (invocado con super() desde los hijos).
 */
public abstract class EntidadBase implements Comparable<EntidadBase> {

    // 'protected': Visible para las clases hijas y el mismo paquete
    protected String id;
    protected String nombre;
    protected double valorBase;

    public EntidadBase(String id, String nombre, double valorBase) {
        this.id = id;
        this.nombre = nombre;
        this.valorBase = valorBase;
    }

    // Métodos Getters (Necesarios para acceder a datos encapsulados)
    public String getId() { return id; }
    public String getNombre() { return nombre; }

    /**
     * 🔥 PREGUNTA DE EXAMEN: EL CONTRATO EQUALS [cite: 358, 414]
     * Dos objetos son "iguales" si tienen el mismo ID, aunque sean
     * instancias diferentes en memoria.
     */
    @Override
    public boolean equals(Object obj) {
        // 1. Verificación de identidad (misma referencia en memoria)
        if (this == obj) return true;

        // 2. Verificación de nulo o clase diferente
        if (obj == null || getClass() != obj.getClass()) return false;

        // 3. Casting seguro (conversión de tipo)
        EntidadBase other = (EntidadBase) obj;

        // 4. Comparación lógica (basada en ID o Patente o DNI)
        return Objects.equals(this.id, other.id);
    }

    /**
     * 🔥 PREGUNTA DE EXAMEN: HASHCODE [cite: 364, 365]
     * Regla de Oro: Si dos objetos son equals() = true, DEBEN tener el mismo hashCode().
     * Si no se cumple, fallarán al usarse en HashSet o HashMap.
     */
    @Override
    public int hashCode() {
        // Se genera basado en el MISMO campo usado en equals (id)
        return Objects.hash(id);
    }

    // Comparable: Define el "orden natural" (por defecto) de los objetos
    @Override
    public int compareTo(EntidadBase o) {
        return this.nombre.compareToIgnoreCase(o.nombre); // Orden alfabético
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Nombre: " + nombre + " | Valor: $" + valorBase;
    }
}