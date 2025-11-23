package com.unidad7.figuras;

public abstract class Figura {
    private String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    // método abstracto
    public abstract double calcularArea();

    public void mostrar() {
        System.out.println(getNombre() + " - Area: " + calcularArea());
    }
}
