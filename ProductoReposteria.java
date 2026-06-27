package reposteria_solid;

public abstract class ProductoReposteria {
    protected String nombre;
    protected int cantidad;

    public ProductoReposteria(String nombre, int cantidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public abstract double calcularSubtotal();

    public abstract String obtenerDescripcion();
}
