package com.unidad7.vehiculos;

public class MainVehiculos {
    public static void main(String[] args) {
        Auto miAuto = new Auto("Toyota", "Corolla", 4);
     
        Vehiculo veh = miAuto; 
        System.out.println("== Kata 1: Vehiculos ==");
        veh.mostrarInfo(); 
    }
}
