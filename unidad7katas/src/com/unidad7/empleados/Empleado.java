package com.unidad7.empleados;

public abstract class Empleado {
    private String nombre;
    private int legajo;

    public Empleado(String nombre, int legajo) {
        this.nombre = nombre;
        this.legajo = legajo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getLegajo() {
        return legajo;
    }

    // método abstracto a implementar
    public abstract double calcularSueldo();

    public void mostrar() {
        System.out.println("Empleado: " + nombre + " (Legajo: " + legajo + ") - Sueldo: " + calcularSueldo());
    }
}
