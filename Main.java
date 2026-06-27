package reposteria_solid;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== SISTEMA PERSONAL DE REPOSTERIA =====");

        System.out.print("Ingrese el nombre del cliente: ");
        String nombreCliente = sc.nextLine();
        System.out.println("Seleccione el tipo de descuento:");
        System.out.println("1. Sin descuento");
        System.out.println("2. Descuento por cumpleanios");
        System.out.println("3. Descuento por cliente frecuente");
        System.out.print("Opcion: ");
        int opcionDescuento = sc.nextInt();
        sc.nextLine();

        Descuento descuento;

        switch (opcionDescuento) {
            case 2:
                descuento = new DescuentoCumpleanios();
                break;
            case 3:
                descuento = new DescuentoClienteFrecuente();
                break;
            default:
                descuento = new SinDescuento();
                break;
        }

        Pedido pedido = new Pedido(nombreCliente, descuento);

        System.out.print("Cuantos productos desea ingresar?: ");
        int numeroProductos = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= numeroProductos; i++) {

            System.out.println("Producto #" + i);
            System.out.println("1. Pastel");
            System.out.println("2. Cupcake");
            System.out.print("Seleccione el tipo de producto: ");
            int tipoProducto = sc.nextInt();
            sc.nextLine();

            System.out.print("Ingrese el nombre del producto: ");
            String nombreProducto = sc.nextLine();

            System.out.print("Ingrese la cantidad: ");
            int cantidad = sc.nextInt();
            sc.nextLine();

            System.out.print("Ingrese el sabor: ");
            String sabor = sc.nextLine();

            if (tipoProducto == 1) {

                System.out.print("Ingrese el tamanio del pastel: ");
                String tamanio = sc.nextLine();

                System.out.print("Ingrese el precio base del pastel: ");
                double precioBase = sc.nextDouble();
                sc.nextLine();

                Pastel pastel = new Pastel(nombreProducto, cantidad, sabor, tamanio, precioBase);

                pastel.hornear();
                pastel.decorar();
                pastel.empaquetar();

                pedido.agregarProducto(pastel);

            } else {

                System.out.print("Ingrese el precio unitario del cupcake: ");
                double precioUnitario = sc.nextDouble();
                sc.nextLine();

                Cupcake cupcake = new Cupcake(nombreProducto, cantidad, sabor, precioUnitario);

                cupcake.hornear();
                cupcake.empaquetar();

                pedido.agregarProducto(cupcake);
            }
        }

        Factura factura = new Factura();
        factura.imprimirFactura(pedido);

        RepositorioPedido repositorio = new RepositorioPedidoConsola();
        GestorPedido gestorPedido = new GestorPedido(repositorio);

        gestorPedido.finalizarPedido(pedido);

        sc.close();
    }
}
