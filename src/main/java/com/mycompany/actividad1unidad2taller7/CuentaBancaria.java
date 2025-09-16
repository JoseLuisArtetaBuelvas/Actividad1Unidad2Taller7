/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividad1unidad2taller7;

/**
 *
 * @author Zaduke
 */
public class CuentaBancaria {
    private String numeroCuenta; // Propiedad privada
    private double saldo; // Propiedad privada
    public String tipoCuenta; // Propiedad pública
    
    // Constructor
    public CuentaBancaria(String numeroCuenta, String tipoCuenta) {
        this.numeroCuenta = numeroCuenta;
        this.tipoCuenta = tipoCuenta;
        this.saldo = 0.0;
    }
    
    // Método get para saldo
    public double getSaldo() {
        return saldo;
    }
    
    // Método set para saldo
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    
    // Método público para mostrar detalles de la cuenta
    public void mostrarDetalles() {
        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.println("Tipo de cuenta: " + tipoCuenta);
        System.out.println("Saldo: " + saldo);
    }
}
