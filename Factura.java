package reposteria_solid;

public class Factura {

    public void imprimirFactura(Pedido pedido) {
        System.out.println("\n========== FACTURA DE REPOSTERIA ==========");
        System.out.println("Cliente: " + pedido.getNombreCliente());
        System.out.println("-------------------------------------------");

        for (ProductoReposteria producto : pedido.getProductos()) {
            System.out.println(producto.obtenerDescripcion());
            System.out.println("Cantidad: " + producto.getCantidad());
            System.out.println("Subtotal producto: $" + producto.calcularSubtotal());
            System.out.println("-------------------------------------------");
        }

        System.out.println("Subtotal general: $" + pedido.calcularSubtotal());
        System.out.println("Descuento aplicado: " + pedido.getDescuento().obtenerDescripcion());
        System.out.println("Total final: $" + pedido.calcularTotalFinal());
        System.out.println("===========================================");
    }
}
