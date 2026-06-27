package reposteria_solid;

public class DescuentoClienteFrecuente implements Descuento {

    @Override
    public double aplicarDescuento(double total) {
        return total * 0.85;
    }

    @Override
    public String obtenerDescripcion() {
        return "Descuento para cliente frecuente del 15%";
    }
}
