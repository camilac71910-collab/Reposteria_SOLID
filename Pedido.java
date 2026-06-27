package reposteria_solid;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private String nombreCliente;
    private List<ProductoReposteria> productos;
    private Descuento descuento;

    public Pedido(String nombreCliente, Descuento descuento) {
        this.nombreCliente = nombreCliente;
        this.descuento = descuento;
        this.productos = new ArrayList<>();
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public List<ProductoReposteria> getProductos() {
        return productos;
    }

    public Descuento getDescuento() {
        return descuento;
    }

    public void agregarProducto(ProductoReposteria producto) {
        productos.add(producto);
    }

    public double calcularSubtotal() {
        double subtotal = 0;

        for (ProductoReposteria producto : productos) {
            subtotal += producto.calcularSubtotal();
        }

        return subtotal;
    }

    public double calcularTotalFinal() {
        return descuento.aplicarDescuento(calcularSubtotal());
    }
}
