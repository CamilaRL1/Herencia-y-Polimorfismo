package com.unidad7.animales;

public class Animal {
    private String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void hacerSonido() {
        System.out.println("El animal hace un sonido generico.");
    }

    public void describirAnimal() {
        System.out.println("Animal: " + nombre);
    }
}
