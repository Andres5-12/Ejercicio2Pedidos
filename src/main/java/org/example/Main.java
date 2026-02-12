package org.example;

public class Main {
    public static void main(String[] args) {

        Productos p1 = new Productos("1236","Arroz","2300");
        Productos p2 = new Productos("4865","Aceite","4600");
        Productos p3 = new Productos("7839","Pan","3200");
        Productos p4 = new Productos("8139","Leche","2500");

        Pedido pedido1 = new Pedido("3454","Mario Yepes");
        Pedido pedido2 = new Pedido("5624","Laura Gonzalez");


        pedido1.crearPedido(p1);
        pedido1.crearPedido(p2);

        pedido1.mostrarDetallePedido();
        pedido2.mostrarDetallePedido();

        pedido2.crearPedido(p1);
        pedido2.crearPedido(p3);
        pedido2.crearPedido(p4);

        for(Object pedido:pedido1.getProducto()){
            System.out.println(pedido);
        }
    }
}
