package com.unidad7.figuras;

public class MainFiguras {
    public static void main(String[] args) {
        Figura[] figuras = new Figura[] {
            new Circulo(3.0),
            new Rectangulo(4.0, 5.0),
            new Circulo(1.5)
        };

        System.out.println("== Kata 2: Figuras ==");
        for (Figura f : figuras) {
            // polimorfismo: llama calcularArea() de la implementación concreta
            f.mostrar();
        }
    }
}
