/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.operaciones;

/**
 *
 * @author mendo
 */
public abstract class Operacion {
    protected double a;
    protected double b;
    
    public Operacion(double a, double b) {
        this.a = a;
        this.b = b;
    }

    // Método abstracto que calcula el resultado de la operación
    public abstract double calcular();

    // Método abstracto que devuelve el nombre de la operación
    public abstract String nombre();
}