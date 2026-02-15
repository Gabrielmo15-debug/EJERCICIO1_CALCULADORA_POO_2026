/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.operaciones;

/**
 *
 * @author mendo
 */
public class Suma extends Operacion {
    
    public Suma(double a, double b) {
        super(a, b);
    }
    
    @Override
    public double calcular() {
        return a + b;
    }
    
    @Override
    public String nombre() {
        return "Suma";
    }
}
