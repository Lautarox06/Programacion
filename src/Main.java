package SistemaUniversal;

import SistemaUniversal.Modelos.*;
import SistemaUniversal.Gestion.GestorInventario;
import SistemaUniversal.Excepciones.ValidacionException;
import SistemaUniversal.Interfaces.Calculable;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        /* * 🔥 PREGUNTA DE EXAMEN: INMUTABILIDAD DE STRINGS [cite: 220, 233]
         * String s = "Hola";
         * s.concat(" Mundo"); -> El resultado se pierde si no se asigna.
         * s sigue valiendo "Hola".
         */
        String prueba = "Hola";
        prueba = prueba.concat(" Mundo"); // Forma correcta

        GestorInventario gestor = new GestorInventario();
        Scanner scanner = new Scanner(System.in);

        // Uso de Lambda con la interfaz funcional
        Calculable calculadora = (precio, cant) -> precio * cant * 1.21; // Precio + IVA

        menuRecursivo(gestor, scanner, calculadora);
    }

    // Ejemplo de recursividad simple para menú
    public static void menuRecursivo(GestorInventario gestor, Scanner sc, Calculable calc) {
        System.out.println("\n1. Agregar | 2. Eliminar | 3. Guardar | 0. Salir");

        int opcion = -1;
        try {
            String input = sc.nextLine();
            opcion = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Error: Ingrese solo números.");
            menuRecursivo(gestor, sc, calc); // Reintentar
            return;
        }

        /**
         * 🔥 PREGUNTA DE EXAMEN: TRY-CATCH-FINALLY [cite: 333, 637]
         * El bloque 'finally' se ejecuta SIEMPRE, haya o no excepción.
         * Orden: try -> catch (si falla) -> finally.
         */
        try {
            if (opcion == 0) return; // Caso base (fin recursión)

            switch (opcion) {
                case 1:
                    System.out.print("ID: "); String id = sc.nextLine();
                    System.out.print("Nombre: "); String nom = sc.nextLine();
                    gestor.agregar(new Producto(id, nom, 100, "General"));
                    break;
                case 2:
                    System.out.print("ID a borrar: ");
                    gestor.eliminarConIterador(sc.nextLine());
                    break;
                case 3:
                    gestor.guardarEnArchivo();
                    break;
            }
        } catch (ValidacionException e) {
            // Captura de nuestra excepción checked
            System.out.println("⚠️ Validación: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️ Error inesperado: " + e.getMessage());
        } finally {
            System.out.println("(Operación finalizada - Bloque finally ejecutado)");
        }

        menuRecursivo(gestor, sc, calc); // Llamada recursiva
    }
}