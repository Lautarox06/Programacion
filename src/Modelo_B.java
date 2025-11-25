// Ejercicio 3: Analizar la Igualdad
// En base al proyecto Tecnologia:
// En la clase Computadora, implementar los métodos para asegurar que dos
// computadoras sean consideradas iguales únicamente si tienen el mismo
// número de serie.

@Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false; // !(o instanceof Computadora) es menos estricto pero válido según contexto, getClass es más seguro para igualdad

    Computadora computadora = (Computadora) o;
    return java.util.Objects.equals(this.numeroSerie, computadora.numeroSerie);
}

@Override
public int hashCode() {
    return java.util.Objects.hash(numeroSerie);
}

// Ejercicio 2: Excepciones
// En base al proyecto Tecnologia:
// Implemente una excepción que deberá lanzarse al intentar crear un objeto
// de tipo Escritorio que posea menos de 5 puertos disponibles.
// La excepción debe ser verificada, por lo que el código que crea un
// Escritorio deberá manejarla mediante try/catch o declararla con throws.
// La clase de la excepción debe incluir:
// Un constructor que reciba un mensaje personalizado.
// Un constructor por defecto con un mensaje predeterminado indicando que
// un escritorio debe tener al menos 5 puertos.

public class PuertosInsuficientesException extends Exception {

    // Constructor que reciba un mensaje personalizado
    public PuertosInsuficientesException(String message) {
        super(message);
    }

    // Constructor por defecto con un mensaje predeterminado
    public PuertosInsuficientesException() {
        super("Error: Un escritorio debe tener al menos 5 puertos disponibles.");
    }
}

// Ejercicio 4: Buscar elemento
// En base al proyecto Tecnologia:
// Implemente el método buscarComputadora (String numeroSerie) en la
// clase Inventario Computadoras.
// El método debe cumplir con los siguientes requisitos:
// - El sistema cuenta con dos listas internas: Escritorio y Laptop.
// - El método debe recibir un número de serie como parámetro.
// - Debe buscar primero en la lista de escritorios y si encuentra un escritorio
// cuyo número de serie coincida exactamente con el número recibido, debe
// retornar ese objeto.
// - Si no se encontró en escritorios, debe buscar en la lista de laptops y si
// encuentra una laptop con el número de serie indicado, debe retornar esa
// laptop.
// - Si el número de serie no coincide con ningún dispositivo de ambas listas,
// el método debe retornar null.

public Computadora buscarComputadora(String numeroSerie) {
    // Buscar primero en la lista de escritorios
    for (Escritorio escritorio : escritorios) {
        if (escritorio.getNumeroSerie().equals(numeroSerie)) {
            return escritorio;
        }
    }

    // Si no se encontró, buscar en la lista de laptops
    for (Laptop laptop : laptops) {
        if (laptop.getNumeroSerie().equals(numeroSerie)) {
            return laptop;
        }
    }

    // Si no coincide con ninguno, retornar null
    return null;
}

// Ejercicio 1: Implementar la interface
// En base al proyecto Tecnologia:
// Implemente en la clase Laptop el método requerido por la interface
// correspondiente.
// El cálculo del precio final debe considerar:
// - Una depreciación del 12% por cada año de uso, debido a que las laptops
// pierden valor más rápido que las computadoras de escritorio.
// - Un descuento adicional del 15% relacionado al desgaste típico de
// portabilidad (batería, pantalla, bisagras, etc.).
// El método debe:
// - Calcular los años de uso,
// - Aplicar la depreciación anual,
// - Aplicar el descuento por portabilidad,
// Y retornar el precio final resultante.

@Override
public double calcularPrecioFinal(double precioBase, int anioActual) { // Asumiendo firma metodo segun contexto
    // Calcular los años de uso (asumiendo atributo anioFabricacion en la clase)
    int aniosUso = anioActual - this.anioFabricacion;
    if (aniosUso < 0) aniosUso = 0;

    double precioDepreciado = precioBase;

    // Aplicar la depreciación anual (12% por año)
    for (int i = 0; i < aniosUso; i++) {
        precioDepreciado = precioDepreciado * 0.88; // 1 - 0.12 = 0.88
    }

    // Aplicar el descuento por portabilidad (15%)
    // Se aplica al resultado de la depreciación
    return precioDepreciado * 0.85; // 1 - 0.15 = 0.85
}