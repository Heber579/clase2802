/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2802;

import java.math.BigDecimal;

/**
 *
 * @author umg
 */
public class Empleado {
    protected String nombre;
    protected BigDecimal salarioBase;

    public Empleado(String nombre, BigDecimal salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }
    public void mostrarDatos(){
        System.out.println("Nombre: "+nombre+" Sueldo: "+salarioBase);
    }
}
