package org.example;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private String codigo;
    private String cliente;

    List<Productos> producto = new ArrayList<>();

    public Pedido() {
    }

    public Pedido(String codigo, String cliente) {
        this.codigo = codigo;
        this.cliente = cliente;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return cliente;
    }

    public void setNombre(String nombre) {
        this.cliente = nombre;
    }

    public List<Productos> getProducto() {
        return producto;
    }

    public void setProducto(List<Productos> producto) {
        this.producto = producto;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "codigo='" + codigo + '\'' +
                ", cliente='" + cliente + '\'' +
                ", producto=" + producto +
                '}';
    }

    public void crearPedido(Productos producto){
        this.producto.add(producto);
    }

    public void mostrarDetallePedido() {

        System.out.println("=================================");
        System.out.println("Código Pedido: " + codigo);
        System.out.println("Cliente: " + cliente);
        System.out.println("Productos:");

        double total = 0;

        for (Productos p : producto) {
            System.out.println(" - " + p.getNombre() +
                    " | Código: " + p.getCodigo() +
                    " | Precio: $" + p.getPrecio());

            total += Double.parseDouble(p.getPrecio());
        }

        System.out.println("Total del pedido: $" + total);
        System.out.println("=================================");
    }

}
