package reposteria_solid;

public class GestorPedido {

    private RepositorioPedido repositorioPedido;

    public GestorPedido(RepositorioPedido repositorioPedido) {
        this.repositorioPedido = repositorioPedido;
    }

    public void finalizarPedido(Pedido pedido) {
        repositorioPedido.guardar(pedido);
    }
}
