import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

abstract class Empleado {
    private int codigo;
    private String nombre;
    private String apellido;
    private String cargo;
    private double sueldoBase;

    public Empleado(int codigo, String nombre, String apellido, String cargo, double sueldoBase) {
        if (sueldoBase < 0) throw new IllegalArgumentException("El sueldo no puede ser negativo");
        this.codigo = codigo;
        this.nombre = nombre;
        this.apellido = apellido;
        this.cargo = cargo;
        this.sueldoBase = sueldoBase;
    }

    public int getCodigo() { return codigo; }
    public String getNombre() { return nombre + " " + apellido; }
    public String getCargo() { return cargo; }
    public double getSueldoBase() { return sueldoBase; }

    public abstract double calcularSueldo();

    @Override
    public String toString() {
        return "Código: " + codigo + ", Nombre: " + getNombre() +
                ", Cargo: " + cargo + ", Sueldo: $" + calcularSueldo();
    }
}





