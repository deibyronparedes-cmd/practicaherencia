package Vista;

import Modelo.Empleado;
import Modelo.Gerente;
import Controlador.NominaControlador;

public class vista {
    public static void main(String[] args){
        System.out.println("Aprendiendo herencia");

        NominaControlador control = new NominaControlador();
        
        // Polimorfismo
        control.registrarEmpleados(new Empleado("Deiby Paredes", 1000));
        control.registrarEmpleados(new Gerente("Deiby Paredes  2", 5000, 500));
        
        // Listado de pagos
        System.out.println("== Listado de pagos ==");
        for (Empleado emp : control.obtenerLista()){
            System.out.println("Nombre: " + emp.getNombre());
            System.out.println("Pago: $ " + emp.calcularPago());
            System.out.println("----------------------------------");
        }
        
        // Sobrecarga
        System.out.println("Prueba de sobrecarga");

        Empleado busqueda1 = control.buscar("edwin gallego");
        Empleado busqueda2 = control.buscar(1);

        System.out.println("Busqueda por nombre: " + 
            (busqueda1 != null ? busqueda1.getNombre() : "no existe"));

        System.out.println("Busqueda por indice: " + 
            (busqueda2 != null ? busqueda2.getNombre() : "no existe"));
    }
}