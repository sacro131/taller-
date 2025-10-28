package com.empresa;

public class Gerente extends Empleado {
    private int tamanoEquipo;

    public Gerente(String nombre, String id, double salario, int tamanoEquipo) {
        super(nombre, id, salario);
        this.tamanoEquipo = tamanoEquipo;
    }

    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + "\nTamaño de equipo: " + tamanoEquipo + "\n";
    }
}
