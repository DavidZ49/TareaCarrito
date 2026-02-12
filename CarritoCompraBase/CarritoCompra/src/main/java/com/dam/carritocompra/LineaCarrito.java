package com.dam.carritocompra;

public class LineaCarrito {

    protected Producto producto;
    protected double cantidad;

    public LineaCarrito(Producto producto, double cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Producto getProducto() {
        return this.producto;
    }

    public double getCantidad() {
        return this.cantidad;
    }

    public double getSubtotal() {
        return producto.getPrecioVenta() * cantidad;
    }

    public void mostrar() {
        System.out.println("Codigo: " + producto.getCodigo());
        System.out.println("Nombre: " + producto.getNombre());
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio de venta: " + producto.getPrecioVenta());
        System.out.println("Subtotal: " + getSubtotal());
    }
}
