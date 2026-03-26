package Controlador;

import Modelo.Empleado;
import java.util.ArrayList;

public class NominaControlador {
    private final ArrayList<Empleado> lista = new ArrayList<>();

    public void registrarEmpleados(Empleado emp){
        lista.add(emp);
    }

    public ArrayList<Empleado> obtenerLista(){
        return lista;
    }

    // Sobrecarga: buscar por nombre
    public Empleado buscar(String nombre){
        for(Empleado e : lista){
            if(e.getNombre().equalsIgnoreCase(nombre)){
                return e;
            }
        }
        return null;
    }

    // Sobrecarga: buscar por índice
    public Empleado buscar(int index){
        if(index >= 0 && index < lista.size()){
            return lista.get(index);
        }
        return null;
    }
}