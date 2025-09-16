/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividad1unidad2taller7;

/**
 *
 * @author Zaduke
 */
public class Empleado {
    public String nombre;
    private double salario; 
    
    public double getSalario() {
        return salario;
    }
    
    public void setSalario(double salario) {
        if (salario >= 0) {
            this.salario = salario;
        }
    }
}
