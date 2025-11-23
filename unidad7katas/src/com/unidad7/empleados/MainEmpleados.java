package com.unidad7.empleados;

import java.util.ArrayList;
import java.util.List;

public class MainEmpleados {
    public static void main(String[] args) {
        List<Empleado> empleados = new ArrayList<>();
        empleados.add(new EmpleadoPlanta("Ana", 1001, 85000.0));
        empleados.add(new EmpleadoTemporal("Luis", 1002, 1500.0, 20));
        empleados.add(new EmpleadoPlanta("Mara", 1003, 95000.0));
        empleados.add(new EmpleadoTemporal("Jose", 1004, 2000.0, 10));

        System.out.println("== Kata 3: Empleados ==");
        for (Empleado e : empleados) {
            
            e.mostrar();

            if (e instanceof EmpleadoPlanta) {
                EmpleadoPlanta p = (EmpleadoPlanta) e;
                System.out.println(" -> Es empleado de planta. Sueldo mensual: " + p.calcularSueldo());
            } else if (e instanceof EmpleadoTemporal) {
                EmpleadoTemporal t = (EmpleadoTemporal) e;
                System.out.println(" -> Es temporal. Pago por hora: " + t.calcularSueldo() / t.getHorasTrabajadas()
                        + " (horas: " + t.getHorasTrabajadas() + ")");
            }
        }
    }
}
