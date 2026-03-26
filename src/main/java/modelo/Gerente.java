package Modelo;

public class Gerente extends Empleado {
    private final double bono;

    public Gerente(String nombre, double salarioBase, double bono){
        super(nombre, salarioBase);
        this.bono = bono;
    }

    @Override
    public double calcularPago(){
        return getSalarioBase() + bono;
    }
}