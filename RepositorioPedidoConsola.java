package reposteria_solid;

public class RepositorioPedidoConsola implements RepositorioPedido {

    @Override
    public void guardar(Pedido pedido) {
        System.out.println("\nPedido registrado correctamente para el cliente: "
                + pedido.getNombreCliente());
    }
}
