/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp4_programacion;

/**
 *
 * @author Magui
 */
public class Tp4_programacion {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Empleado e1 = new Empleado(1, "Carlos", "Administrador", 35000);
        Empleado e2 = new Empleado(2, "Beatriz", "Analista", 40000);
        Empleado e3 = new Empleado("Alberto","Contador");
        Empleado e4 = new Empleado("Diana", "Desarrolladora");
        
        // antes de los aumentos
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);
        System.out.println(e4);        
        
        // aplicamos aumentos
        e1.actualizarSalario(10); //porcentaje
        e2.actualizarSalario(10000); //monto fijo
        e3.actualizarSalario(5); //porcentaje
        e4.actualizarSalario(15000); //monto fijo
        
        // luego de los aumentos
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);
        System.out.println(e4);
        
        //total de empleados
        System.out.println("Total de empleados: " + Empleado.mostrarTotalEmpleados());
    }    
}
