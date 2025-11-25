package SistemaUniversal.Gestion;

import SistemaUniversal.Modelos.EntidadBase;
import SistemaUniversal.Excepciones.ValidacionException;
import java.util.*;
import java.io.*;

public class GestorInventario {

    /**
     * 📘 TEORÍA DE COLECCIONES[cite: 60, 331]:
     * - List (ArrayList): Permite duplicados, mantiene orden de inserción.
     * - Set (HashSet): NO permite duplicados (usa equals/hashCode), NO garantiza orden.
     * - Map (HashMap): Estructura Clave-Valor.
     */
    private List<EntidadBase> lista;
    private Set<String> idsRegistrados; // Para validar duplicados rápido

    public GestorInventario() {
        this.lista = new ArrayList<>();
        this.idsRegistrados = new HashSet<>();
    }

    public void agregar(EntidadBase entidad) throws ValidacionException {
        // Validacion lógica
        if (idsRegistrados.contains(entidad.getId())) {
            throw new ValidacionException("El ID " + entidad.getId() + " ya existe.");
        }

        lista.add(entidad);
        idsRegistrados.add(entidad.getId());
    }

    /**
     * 🔥 PREGUNTA DE EXAMEN: BORRAR EN UNA COLECCIÓN [cite: 497, 500]
     * INCORRECTO: Usar for-each (for(Entidad e : lista)) y llamar a lista.remove(e).
     * Esto lanza ConcurrentModificationException.
     * CORRECTO: Usar Iterator o removeIf (Java 8).
     */
    public boolean eliminarConIterador(String id) {
        Iterator<EntidadBase> it = lista.iterator();
        while (it.hasNext()) {
            EntidadBase actual = it.next();
            if (actual.getId().equalsIgnoreCase(id)) {
                it.remove(); // Única forma segura de borrar mientras se recorre (pre-Java 8)
                idsRegistrados.remove(id);
                return true;
            }
        }
        return false;
    }

    // Alternativa moderna (Java 8+) que seguro suma puntos
    public boolean eliminarConLambda(String id) {
        boolean borrado = lista.removeIf(e -> e.getId().equalsIgnoreCase(id));
        if (borrado) idsRegistrados.remove(id);
        return borrado;
    }

    /**
     * 📘 TEORÍA DE ARCHIVOS[cite: 483, 508]:
     * - BufferedWriter: Escribe texto.
     * - close(): Cierra el flujo y libera recursos (IMPORTANTE).
     * - flush(): Fuerza el vaciado del buffer al archivo (sin cerrar).
     */
    public void guardarEnArchivo() {
        // Try-with-resources: Cierra automáticamente el archivo (llama a close())
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("inventario.txt"))) {
            for (EntidadBase e : lista) {
                writer.write(e.toString());
                writer.newLine(); // Salto de línea [cite: 712]
            }
            System.out.println("Archivo guardado. (Flush y Close automáticos)");
        } catch (IOException e) {
            System.out.println("Error de E/S: " + e.getMessage());
        }
    }
}