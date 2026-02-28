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
public class Desarrollador extends Empleado {
    private String lenguajePrincipal;
    
    public Desarrollador(String nombre, BigDecimal salarioBase,String lenguajePrincipal) {
        super(nombre, salarioBase);
        this.lenguajePrincipal=lenguajePrincipal;
    }
    @Override
    public void mostrarDatos(){
        super.mostrarDatos();
    System.out.println("Especialidad: "+lenguajePrincipal);
}
    /**
     * @return the lenguajePrincipal
     */
    public String getLenguajePrincipal() {
        return lenguajePrincipal;
    }

    /**
     * @param lenguajePrincipal the lenguajePrincipal to set
     */
    public void setLenguajePrincipal(String lenguajePrincipal) {
        this.lenguajePrincipal = lenguajePrincipal;
    }
    
}
