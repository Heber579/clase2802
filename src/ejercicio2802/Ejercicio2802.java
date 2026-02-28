/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio2802;

import java.math.BigDecimal;

/**
 *
 * @author umg
 */
public class Ejercicio2802 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Desarrollador desarrollador=new Desarrollador("Pedro", new BigDecimal(100), "Java");
        System.out.println("++++++++++++DATOS DESARROLLADOR+++++++++");
        System.out.println("Nombre: "+desarrollador.nombre);
        System.out.println("Sueldo: "+desarrollador.salarioBase);
        System.out.println("Lenguaje: "+desarrollador.getLenguajePrincipal());
        
        Gerente gerente=new Gerente("Juan", new BigDecimal(544), new BigDecimal(465));
        System.out.println("+++++++++++DATOS GERENTE++++++++");
        System.out.println("Nombre: "+gerente.nombre);
        System.out.println("Sueldo: "+gerente.salarioBase);
        System.out.println("Bono: "+gerente.getBono());
        
        System.out.println("++IMPRESION DESDE CLASE DESARROLLADOR++");
        desarrollador.mostrarDatos();
    }
    
}
