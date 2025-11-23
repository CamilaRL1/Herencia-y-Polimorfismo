package com.unidad7.empleados;

public class EmpleadoTemporal extends Empleado {
    private double pagoPorHora;
    private int horasTrabajadas;

    public EmpleadoTemporal(String nombre, int legajo, double pagoPorHora, int horasTrabajadas) {
        super(nombre, legajo);
        this.pagoPorHora = pagoPorHora;
        this.horasTrabajadas = horasTrabajadas;
    }

    @Override
    public double calcularSueldo() {
        return pagoPorHora * horasTrabajadas;
    }
    public int getHorasTrabajadas() {
    return horasTrabajadas;
}

}
