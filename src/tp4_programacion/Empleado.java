/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp4_programacion;

/**
 *
 * @author Magui
 */
public class Empleado {
    
    private int id; 
    private String nombre;
    private String puesto;
    private double salario;
    private static int totalEmpleados = 0;
    
    // Constructor con todos los atributos
    public Empleado(int id, String nombre, String puesto, double salario){
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        Empleado.totalEmpleados++; 
    }
    
    // Constructor con solo nombre y puesto
    public Empleado(String nombre, String puesto){
        this.nombre = nombre;
        this.puesto = puesto;
        this.id = ++Empleado.totalEmpleados; // id auotmatico
        this.salario = 30000; // salario por defecto
    }
    
    // porcentaje de aumento
    public void actualizarSalario(double porcentaje) {
        if (porcentaje > 0){
            this.salario += this.salario * (porcentaje / 100);
        }
    }
    
    // cantidad fija de aumento
    public void actualizarSalario(int monto){
        if (monto > 0){
            this.salario += monto;
        }
    }
    
    public static int mostrarTotalEmpleados(){
        return totalEmpleados;
    }
    
    // getters
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPuesto() {
        return puesto;
    }

    public double getSalario() {
        return salario;
    }
    
    // setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public void setSalario(double salario) {
        if (salario > 0){
            this.salario = salario;        
        }
    }
    
    @Override
    public String toString(){
        return "Empleado: [id=" + id + ", nombre=" + nombre + ", puesto=" + puesto + ", salario=" + salario + "]";
    }
}
