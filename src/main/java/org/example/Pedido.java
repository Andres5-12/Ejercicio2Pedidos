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

    @Override
    public String toString() {
        return "Pedido{" +
                "codigo='" + codigo + '\'' +
                ", cliente='" + cliente + '\'' +
                '}';
    }

    public void crearPedido(Productos producto){
        this.producto.add(producto);
    }
}
