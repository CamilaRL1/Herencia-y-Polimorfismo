package com.unidad7.animales;

import java.util.ArrayList;
import java.util.List;

public class MainAnimal {
    public static void main(String[] args) {
        List<Animal> animales = new ArrayList<>();
        animales.add(new Perro("Rex"));
        animales.add(new Gato("Mishi"));
        animales.add(new Vaca("Lola"));
        animales.add(new Animal("Max"));

        System.out.println("== Kata 4: Animales ==");
        for (Animal a : animales) {
            a.describirAnimal();
            a.hacerSonido(); 
            System.out.println("---");
        }
    }
}
