package reposteria_solid;

public class DescuentoCumpleanios implements Descuento {

    @Override
    public double aplicarDescuento(double total) {
        return total * 0.90;
    }

    @Override
    public String obtenerDescripcion() {
        return "Descuento por cumpleanios del 10%";
    }
}
