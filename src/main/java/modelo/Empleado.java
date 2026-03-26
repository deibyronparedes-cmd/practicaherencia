package Modelo;

public class Empleado {
    private final String nombre;
    private final double salarioBase;
    
    public Empleado(String nombre, double salarioBase){
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    // Método polimórfico
    public double calcularPago(){
        return salarioBase;
    }

    public String getNombre(){
        return nombre;
    }

    public double getSalarioBase(){
        return salarioBase;
    }
}