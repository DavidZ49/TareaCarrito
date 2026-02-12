
package com.dam.carritocompra;

public class ProductoUnidad extends Producto {

    protected int stock;

    public ProductoUnidad(String codigo, String nombre, double precioBase, int stock) {
        super(codigo, nombre, precioBase);
        this.stock = stock;
    }

    public int getStock() {
        return this.stock;
    }

    public boolean hayStock(int unidades) {
        return unidades > 0 && this.stock >= unidades;
    }

    public boolean descontarStock(int unidades) {
        if (hayStock(unidades)) {
            this.stock -= unidades;
            return true;
        }
        return false;
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Stock:" + this.stock);
    }
}

