/*
Actualmente, el sistema considera que dos animales son iguales
si tienen el mismo nombre. Modifique la clase Animalito para que
dos animales sean considerados iguales únicamente si coinciden en
nombre Y especie. Actualice el hashCode acorde a esto.
 */

// Reemplazar los métodos equals y hashCode en Animalito.java

@Override
public boolean equals(Object obj) {
    // 1. Verificar identidad
    if (this == obj) return true;

    // 2. Verificar nulidad y clase
    if (obj == null || getClass() != obj.getClass()) return false;

    // 3. Casting
    Animalito other = (Animalito) obj;

    // 4. Comparación de Nombre Y Especie (Usando Objects para evitar NullPointer)
    return java.util.Objects.equals(this.nombre, other.nombre) &&
            java.util.Objects.equals(this.especie, other.especie);
}

@Override
public int hashCode() {
    // El hash debe generarse con los mismos campos usados en equals
    return java.util.Objects.hash(nombre, especie);
}

/*
Implemente una nueva excepción verificada llamada EdadInvalidaException.
Modifique la clase Animalito (o sus hijas) para que, al intentar crear un
animal, si la edad es negativa o mayor a 100 años, se lance esta excepción.
Asegúrese de propagarla correctamente.
*/
// Solución Parte A: La Excepción (EdadInvalidaException.java)
package Parciales.Parcial2025.Segundo.Veterinaria;

public class EdadInvalidaException extends Exception {

    public EdadInvalidaException(String mensaje) {
        super(mensaje);
    }

    public EdadInvalidaException() {
        super("Error: La edad ingresada no es válida para un animal.");
    }
}

// Solución Parte B: Modificación en Constructor (Animalito.java)
// Modificar la firma del constructor para lanzar la excepción
public Animalito(String especie, int edad, String nombre, double peso) throws EdadInvalidaException {

    // Validación de edad
    if (edad < 0 || edad > 100) {
        throw new EdadInvalidaException("La edad debe estar entre 0 y 100 años. Recibido: " + edad);
    }

    this.especie = especie.toUpperCase();
    this.edad = edad;
    this.nombre = nombre.toUpperCase();
    this.peso = peso;
}

/*
Cree una interfaz Alimentable con el método void comer(double gramos).
Implemente esta interfaz en la clase Caceras. Cuando un animal cazador
come, su peso debe aumentar en un 10% de la cantidad de gramos ingeridos
(convertidos a kg).
 */

// Solución Parte A: La Interfaz (Alimentable.java)
package Parciales.Parcial2025.Segundo.Veterinaria;

public interface Alimentable {
    void comer(double gramos);
}

// Solución Parte B: Implementación en Caceras.java
// 1. Modificar la definición de la clase
class Caceras extends Animalito implements Cuidados, Alimentable {

    // ... constructores y métodos existentes ...

    // 2. Implementar el método de la interfaz
    @Override
    public void comer(double gramos) {
        // Convertir gramos a kg (1000g = 1kg)
        double comidaEnKg = gramos / 1000.0;

        // Aumentar peso en un 10% de lo comido
        double aumento = comidaEnKg * 0.10;

        this.peso = this.peso + aumento;

        System.out.println("Animal alimentado. Nuevo peso: " + this.peso + "kg");
    }
}

/*
Implemente en la clase Inventario un método llamado
obtenerAnimalesPorPesoMinimo(double pesoMinimo). Este
método debe retornar una lista única que contenga tanto aves
como cazadores que superen el peso indicado.
*/
// Importar List y ArrayList al inicio
  import java.util.List;
  import java.util.ArrayList;

public List<Animalito> obtenerAnimalesPorPesoMinimo(double pesoMinimo) {
    List<Animalito> resultado = new ArrayList<>();

    // Buscar en Avicolas
    for (Avicolas a : avicolas) {
        if (a.getPeso() > pesoMinimo) {
            resultado.add(a);
        }
    }

    // Buscar en Caceras
    for (Caceras c : caceras) {
        if (c.getPeso() > pesoMinimo) {
            resultado.add(c);
        }
    }

    return resultado;
}

// VERSION CON STREAMS (JAVA 8+) - Más elegante para el examen
  /*
  public List<Animalito> obtenerAnimalesPorPesoMinimoStream(double pesoMinimo) {
      List<Animalito> resultado = new ArrayList<>();

      resultado.addAll(avicolas.stream().filter(a -> a.getPeso() > pesoMinimo).toList());
      resultado.addAll(caceras.stream().filter(c -> c.getPeso() > pesoMinimo).toList());

      return resultado;
  }
  */

/*
Implemente un método en Inventario llamado exportarReporte(String nombreArchivo)
que guarde en un archivo de texto la lista de todos los animales registrados, uno
por línea, usando su método toString.
 */
// Importaciones necesarias
  import java.io.BufferedWriter;
  import java.io.FileWriter;
  import java.io.IOException;

public void exportarReporte(String nombreArchivo) {
    // Uso de try-with-resources para cerrar automáticamente
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo))) {

        writer.write("=== REPORTE DE ANIMALES ===\n");

        // Escribir Avicolas
        for (Avicolas a : avicolas) {
            writer.write(a.toString());
            writer.newLine(); // Salto de línea
        }

        // Escribir Caceras
        for (Caceras c : caceras) {
            writer.write(c.toString());
            writer.newLine();
        }

        System.out.println("Reporte exportado correctamente a " + nombreArchivo);

    } catch (IOException e) {
        System.out.println("Error al escribir el archivo: " + e.getMessage());
    }
}