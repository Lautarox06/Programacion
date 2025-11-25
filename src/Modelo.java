// Ejercicio 4: Agregar elemento
// En base al proyecto Concesionario:
// Implemente en la clase Inventario el método agregarAuto (Auto auto).
// Este método debe:
// Verificar si en la colección interna de autos ya existe un auto con la
// misma patente que el auto recibido como parámetro.
// - Si no existe, debe agregar el auto a la lista y devolver true.
// - Si ya existe un auto con esa patente, no debe agregarlo y debe devolver
// false.
// @param auto El auto a agregar al inventario
// @return true si el auto fue agregado exitosamente, false si ya existe un auto con esa patente

public boolean agregarAuto(Auto auto) {
    // Verificar si ya existe un auto con la misma patente
    for (Auto autoExistente : autos) {
        if (autoExistente.getPatente().equalsIgnoreCase(auto.getPatente())) {
            // Ya existe un auto con esa patente, no se agrega
            return false;
        }
    }
    // No existe un auto con esa patente, se agrega a la lista
    autos.add(auto);
    return true;
}

// Ejercicio 2: Excepciones
// En base al proyecto Concesionario
// Cree una excepción que debe lanzarse cuando se intente crear un objeto
// Auto con una cantidad de puertas menor a 3.
// La excepción debe ser verificada, por lo tanto el código que construye un
// Auto deberá manejarla con try/catch o declararla con throws.
// La clase de la excepción debe incluir:
// Un constructor que reciba un mensaje personalizado.
// Un constructor por defecto con un mensaje predeterminado indicando que
// un auto debe tener al menos 3 puertas.

public class CantidadPuertasInvalidaException extends Exception {

    // Constructor que recibe un mensaje personalizado
    public CantidadPuertasInvalidaException(String mensaje) {
        super(mensaje);
    }

    // Constructor por defecto con mensaje predeterminado
    public CantidadPuertasInvalidaException() {
        super("Error: Un auto debe tener al menos 3 puertas.");
    }
}

// Ejercicio 1: Implementar la interface
// En base al proyecto Concesionario
// - Un porcentaje adicional según la cantidad de puertas:
// 3 puertas -> 30%
// 4 puertas -> 40%
// Cualquier otra cantidad -> 35%
// El método debe devolver el precio final aplicando primero la depreciación y
// luego el porcentaje adicional según las puertas.

@Override
public double calcularPrecioVenta(double precioBase, int antiguedad) {
    // Asumiendo una depreciación base (ej. 5% anual, ya que la consigna no especifica el valor exacto de depreciación aquí, solo el orden)
    double precioConDepreciacion = precioBase - (precioBase * (antiguedad * 0.05));

    double porcentajePuertas;
    if (this.cantidadPuertas == 3) {
        porcentajePuertas = 0.30;
    } else if (this.cantidadPuertas == 4) {
        porcentajePuertas = 0.40;
    } else {
        porcentajePuertas = 0.35;
    }

    // Aplicar porcentaje adicional
    return precioConDepreciacion * (1 + porcentajePuertas);
}

// Ejercicio 3: Analizar la Igualdad
// En base al proyecto Concesionario
// Implementar los métodos para determinar si dos vehículos se consideran
// iguales únicamente si tienen la misma patente.

@Override
public boolean equals(Object obj) {
    // Verificar si es la misma referencia
    if (this == obj) return true;

    // Verificar si el objeto es null o de distinta clase
    if (obj == null || getClass() != obj.getClass()) return false;

    // Castear a Vehiculo
    Vehiculo other = (Vehiculo) obj;

    // Comparar las patentes (usando Objects.equals para evitar NullPointerException)
    return java.util.Objects.equals(this.patente, other.patente);
}

@Override
public int hashCode() {
    // Calcular el hash basado en la patente
    return java.util.Objects.hash(patente);
}

