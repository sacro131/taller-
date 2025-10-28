package com.empresa;

public class Desarrollador extends Empleado {
    private String lenguajeProgramacion;

    public Desarrollador(String nombre, String id, double salario, String lenguajeProgramacion) {
        super(nombre, id, salario);
        this.lenguajeProgramacion = lenguajeProgramacion;
    }

    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + "\nLenguaje: " + lenguajeProgramacion + "\n";
    }
}
