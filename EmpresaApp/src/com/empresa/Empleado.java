package com.empresa;

public class Empleado {
    protected String nombre;
    protected String id;
    protected double salario;

    public Empleado(String nombre, String id, double salario) {
        this.nombre = nombre;
        this.id = id;
        this.salario = salario;
    }

    public String mostrarInfo() {
        return "Nombre: " + nombre + "\nID: " + id + "\nSalario: " + salario;
    }
}
