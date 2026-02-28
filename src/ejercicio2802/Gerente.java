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
public class Gerente extends Empleado {
    private BigDecimal bono;

    public Gerente(String nombre, BigDecimal salarioBase, BigDecimal bono) {
        super(nombre, salarioBase);
        this.bono = bono;
        
    }

    /**
     * @return the bono
     */
    public BigDecimal getBono() {
        return bono;
    }

    /**
     * @param bono the bono to set
     */
    public void setBono(BigDecimal bono) {
        this.bono = bono;
    }
    
}
