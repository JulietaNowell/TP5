/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Punto10;

/**
 *
 * @author jnowell
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria("1234567890123456789012", 50000.0, "X1Y2Z3", "2025-09-10");
        Titular titular = new Titular("Andres Lopez", "33444555");

        // establecer relación bidireccional
        titular.setCuenta(cuenta);

        cuenta.mostrarInfo();
    }
    
}
