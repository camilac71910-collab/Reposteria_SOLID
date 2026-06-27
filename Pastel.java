package reposteria_solid;

public class Pastel extends ProductoReposteria implements Horneable, Decorable, Empaquetable {

    private String sabor;
    private String tamanio;
    private double precioBase;

    public Pastel(String nombre, int cantidad, String sabor, String tamanio, double precioBase) {
        super(nombre, cantidad);
        this.sabor = sabor;
        this.tamanio = tamanio;
        this.precioBase = precioBase;
    }

    @Override
    public double calcularSubtotal() {
        return cantidad * precioBase;
    }

    @Override
    public String obtenerDescripcion() {
        return "Pastel: " + nombre + " | Sabor: " + sabor + " | Tamanio: " + tamanio;
    }

    @Override
    public void hornear() {
        System.out.println("Horneando el pastel de " + sabor + "...");
    }

    @Override
    public void decorar() {
        System.out.println("Decorando el pastel " + nombre + "...");
    }

    @Override
    public void empaquetar() {
        System.out.println("Empaquetando el pastel...");
    }
}
