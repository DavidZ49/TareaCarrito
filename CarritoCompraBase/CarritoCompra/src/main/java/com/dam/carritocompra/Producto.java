package com.dam.carritocompra;

public class Producto {

    protected String codigo;
    protected String nombre;
    protected double precioBase;
    protected boolean disponible;

    public Producto(String codigo, String nombre, double precioBase) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.disponible = true;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getNombre() {
        return this.nombre;
    }

    public double getPrecioBase() {
        return this.precioBase;
    }

    public boolean isDisponible() {
        return this.disponible;
    }

    public boolean desactivar() {
        if (disponible) {
            disponible = false;
            return true;
        }
        return false;
    }

    public boolean activar() {
        if (!disponible) {
            disponible = true;
            return true;
        }
        
        return false;
    }

    public double getPrecioVenta() {
        return this.precioBase;
    }

    public void mostrar() {
        System.out.println("Codigo: " + this.codigo);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Precio Base: " + this.precioBase);
        System.out.println("Estado: " + (this.disponible ? "No disponible" : "Disponible"));
    }
}
