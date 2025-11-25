package SistemaUniversal.Modelos;

public class Producto extends EntidadBase {
    private String categoria;

    public Producto(String id, String nombre, double valorBase, String categoria) {
        // 'super' llama al constructor de la clase padre (EntidadBase)
        super(id, nombre, valorBase);
        this.categoria = categoria;
    }

    // Sobrescritura de método (Polimorfismo dinámico)
    @Override
    public String toString() {
        return super.toString() + " | Cat: " + categoria;
    }
}{
}
