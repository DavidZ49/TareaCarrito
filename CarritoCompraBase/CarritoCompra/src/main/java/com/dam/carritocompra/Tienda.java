package com.dam.carritocompra;

public class Tienda {

    protected String nombre;
    protected Producto[] catalogo;
    protected int numProductos;

    public Tienda(String nombre) {
    }

    public boolean agregarProducto(Producto p) {
        return false;
    }

    public Producto buscarProducto(String codigo) {
        return null;
    }

    public void mostrarCatalogo() {
    }

    public boolean comprar(Carrito c, String codigo, double cantidad) {
        return false;
    }
}
