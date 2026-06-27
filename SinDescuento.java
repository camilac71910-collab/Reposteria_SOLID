package reposteria_solid;

public class SinDescuento implements Descuento {

    @Override
    public double aplicarDescuento(double total) {
        return total;
    }

    @Override
    public String obtenerDescripcion() {
        return "Sin descuento";
    }
}
