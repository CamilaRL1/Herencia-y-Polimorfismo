package com.unidad.main;

import com.unidad7.vehiculos.MainVehiculos;
import com.unidad7.figuras.MainFiguras;
import com.unidad7.empleados.MainEmpleados;
import com.unidad7.animales.MainAnimal;

public class MainAll {
    public static void main(String[] args) {
        System.out.println("===== EJECUTANDO TODAS LAS KATAS =====\n");
        MainVehiculos.main(args);
        System.out.println();

        MainFiguras.main(args);
        System.out.println();

        MainEmpleados.main(args);
        System.out.println();

        MainAnimal.main(args);
        System.out.println("===== FIN =====");
    }
}
