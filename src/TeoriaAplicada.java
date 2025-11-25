package GuiaDeEstudio;

import java.util.*;
import java.io.IOException;

/**
 * =================================================================================
 * 📘 GUÍA TEÓRICA INTERACTIVA - JAVA POO
 * =================================================================================
 * Este archivo resume los conceptos teóricos clave para el examen.
 * EJECUTA este archivo para ver la salida en consola y entender los conceptos.
 * =================================================================================
 */
public class TeoriaAplicada {

    public static void main(String[] args) {
        System.out.println("=== 1. TEORÍA DE COLECCIONES ===");
        demostracionColecciones();

        System.out.println("\n=== 2. EQUALS Y HASHCODE (La trampa del examen) ===");
        demostracionEqualsHashCode();

        System.out.println("\n=== 3. EXCEPCIONES Y BLOQUES ===");
        demostracionExcepciones();

        System.out.println("\n=== 4. STRING E INMUTABILIDAD ===");
        demostracionStrings();
    }

    // =============================================================================
    // 1. COLECCIONES: List vs Set vs Map
    // =============================================================================
    public static void demostracionColecciones() {
        /**
         * TEORÍA:
         * - List (ArrayList): Permite duplicados, mantiene orden de inserción.
         * - Set (HashSet): NO permite duplicados, NO garantiza orden.
         * - Map (HashMap): Clave-Valor. Claves únicas.
         */

        // 1. LISTA
        List<String> lista = new ArrayList<>();
        lista.add("A");
        lista.add("A"); // Duplicado permitido
        System.out.println("List (permite duplicados): " + lista);

        // 2. SET
        Set<String> conjunto = new HashSet<>();
        conjunto.add("A");
        conjunto.add("A"); // Duplicado ignorado
        System.out.println("Set (ignora duplicados): " + conjunto);

        [cite_start]// 3. LA TRAMPA DEL ITERADOR (Pregunta común de examen) [cite: 99, 102]
        // Error común: Borrar dentro de un for-each lanza ConcurrentModificationException
        // Solución: Usar Iterator.
        List<String> paraBorrar = new ArrayList<>(Arrays.asList("Uno", "Dos", "Tres"));
        Iterator<String> it = paraBorrar.iterator();
        while(it.hasNext()) {
            String elemento = it.next();
            if(elemento.equals("Dos")) {
                it.remove(); // FORMA SEGURA DE BORRAR
            }
        }
        System.out.println("Lista tras borrado seguro con Iterator: " + paraBorrar);
    }

    // =============================================================================
    // 2. EL CONTRATO EQUALS() Y HASHCODE()
    // =============================================================================
    public static void demostracionEqualsHashCode() {
        /**
         * [cite_start]TEORÍA[cite: 19, 680, 686]:
         * - Si sobrescribes equals(), DEBES sobrescribir hashCode().
         * - Contrato: Si a.equals(b) es true, entonces a.hashCode() == b.hashCode().
         * - Si fallas en esto, los objetos no se encontrarán en un HashSet o HashMap.
         */

        // Clase interna para el ejemplo
        class Alumno {
            String legajo;
            public Alumno(String l) { this.legajo = l; }

            // Equals correcto: compara contenido, no referencias de memoria
            @Override
            public boolean equals(Object o) {
                if (this == o) return true;
                if (o == null || getClass() != o.getClass()) return false;
                Alumno alumno = (Alumno) o;
                return Objects.equals(legajo, alumno.legajo);
            }

            // HashCode correcto: genera el hash basado en el mismo campo que equals
            @Override
            public int hashCode() {
                return Objects.hash(legajo);
            }
        }

        Alumno a1 = new Alumno("123");
        Alumno a2 = new Alumno("123");

        System.out.println("a1.equals(a2): " + a1.equals(a2)); // true
        // Si no tuviera hashCode, el Set de abajo tendría tamaño 2 (ERROR LÓGICO)
        Set<Alumno> alumnos = new HashSet<>();
        alumnos.add(a1);
        alumnos.add(a2);
        System.out.println("Tamaño del Set (debe ser 1): " + alumnos.size());
    }

    // =============================================================================
    // 3. EXCEPCIONES: CHECKED VS UNCHECKED & FINALLY
    // =============================================================================
    public static void demostracionExcepciones() {
        /**
         * [cite_start]TEORÍA[cite: 152, 219, 276]:
         * - Checked (Verificadas): Heredan de Exception. Obligan a try-catch (ej. IOException).
         * - Unchecked (Runtime): Heredan de RuntimeException. No obligan (ej. NullPointerException).
         * - Finally: Se ejecuta SIEMPRE, haya error o no.
         */

        try {
            System.out.println("1. Intentando ejecutar...");
            throw new RuntimeException("Error simulado");
            // System.out.println("Esto no se ejecuta");
        } catch (RuntimeException e) {
            System.out.println("2. Capturamos el error: " + e.getMessage());
        } finally {
            [cite_start]// Esto es crucial para preguntas tipo "¿Cuál es la salida?" [cite: 125]
            System.out.println("3. BLOQUE FINALLY (Siempre se ejecuta)");
        }

        [cite_start]// Ejemplo de sintaxis throws [cite: 219]
        // void metodo() throws IOException {} // CORRECTO
    }

    // =============================================================================
    // 4. STRINGS: INMUTABILIDAD
    // =============================================================================
    public static void demostracionStrings() {
        /**
         * [cite_start]TEORÍA[cite: 541]:
         * - Los objetos String son INMUTABLES.
         * - Una vez creados, no cambian. Métodos como concat() o toUpperCase()
         * devuelven UN NUEVO String, no modifican el original.
         */

        String s = "Hola";
        s.concat(" Mundo"); // Esto se pierde en el limbo
        System.out.println("String original (sigue siendo 'Hola'): " + s);

        // Forma correcta:
        s = s.concat(" Mundo"); // Reasignamos la variable
        System.out.println("String reasignado: " + s);

        // StringBuilder: Es mutable (se usa para muchas concatenaciones)
        StringBuilder sb = new StringBuilder("Hola");
        sb.append(" MundoMutable");
        System.out.println("StringBuilder: " + sb.toString());
    }
}