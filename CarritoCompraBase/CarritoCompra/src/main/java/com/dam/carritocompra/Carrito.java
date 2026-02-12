package com.dam.carritocompra;

public class Carrito {

    protected LineaCarrito[] lineas;
    protected int numLineas;

    public Carrito() {
        lineas = new LineaCarrito[20];
        numLineas = 0;
    }

    public int getNumLineas() {
        return this.numLineas;
    }

    public boolean estaVacio() {
        return false;
    }

    public LineaCarrito buscarLinea(String codigo) {
        return null;
    }

    public boolean agregar(Producto p, double cantidad) {
        return false;
    }

    public boolean eliminar(String codigo) {
        return false;
    }

    public void vaciar() {
    }

    public double calcularSubtotal() {
        return 0;
    }

    public double calcularDescuento() {
        return 0;
    }

    public double calcularTotal() {
        return 0;
    }

    public void mostrarTicket() {
    }
}
