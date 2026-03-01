/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio5;

public class Operacion {
    
    private double suma;
    private double x;
    private double y;
    
    public Operacion() {
        suma = 0;
    }
    
    public void ejecutarAlgoritmo() {
        
        x = 20;
        suma = suma + x;
        
        y = 40;
        x = x + Math.pow(y, 2);
        
        suma = suma + (x / y);
    }
    
    public double getSuma() {
        return suma;
    }
}