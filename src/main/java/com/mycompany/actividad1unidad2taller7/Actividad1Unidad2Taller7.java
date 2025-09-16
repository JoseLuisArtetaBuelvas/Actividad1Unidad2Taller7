/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.actividad1unidad2taller7;

/**
 *
 * @author Zaduke
 */
public class Actividad1Unidad2Taller7 {

    public static void main(String[] args) {
               System.out.println("=== EJERCICIO 1: CLASE EMPLEADO ===");
        Empleado empleado = new Empleado();
        
        // Acceder a la propiedad pública nombre
        empleado.nombre = "Juan Pérez";
        
        // Usar métodos get y set para salario
        empleado.setSalario(2500.0);
        
        System.out.println("Nombre: " + empleado.nombre);
        System.out.println("Salario: " + empleado.getSalario());
        
        System.out.println("\n=== EJERCICIO 2: CLASE CUENTA BANCARIA ===");
        CuentaBancaria cuenta = new CuentaBancaria("12345", "Ahorros");
        
        // Acceder a la propiedad pública
        cuenta.tipoCuenta = "Corriente";
        
        // Usar métodos get y set para saldo
        cuenta.setSaldo(1500.0);
        
        // Mostrar detalles
        cuenta.mostrarDetalles();
        
        // Intentar acceder directamente a numeroCuenta (causará error de compilación)
        // System.out.println(cuenta.numeroCuenta); // Error: numeroCuenta has private access
        
        System.out.println("\n=== EJERCICIO 3: CLASE UTILIDADES ===");
        // Acceder a los métodos públicos y validar funcionamiento
        double num1 = 10.0;
        double num2 = 5.0;
        
        System.out.println("Suma: " + Utilidades.suma(num1, num2));
        System.out.println("Resta: " + Utilidades.resta(num1, num2));
        System.out.println("Multiplicación: " + Utilidades.multiplicacion(num1, num2));
        System.out.println("División: " + Utilidades.division(num1, num2));
    }
}
