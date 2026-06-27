package reposteria_solid;

public class Cupcake extends ProductoReposteria implements Horneable, Empaquetable {

    private String sabor;
    private double precioUnitario;

    public Cupcake(String nombre, int cantidad, String sabor, double precioUnitario) {
        super(nombre, cantidad);
        this.sabor = sabor;
        this.precioUnitario = precioUnitario;
    }

    @Override
    public double calcularSubtotal() {
        return cantidad * precioUnitario;
    }

    @Override
    public String obtenerDescripcion() {
        return "Cupcake: " + nombre + " | Sabor: " + sabor;
    }

    @Override
    public void hornear() {
        System.out.println("Horneando cupcakes de " + sabor + "...");
    }

    @Override
    public void empaquetar() {
        System.out.println("Empaquetando cupcakes...");
    }
}
