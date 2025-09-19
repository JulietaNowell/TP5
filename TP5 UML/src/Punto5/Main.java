/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Punto5;

/**
 *
 * @author jnowell
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Computadora pc = new Computadora("Dell", "SN12345", "B450M", "AMD B450");
        Propietario propietario = new Propietario("Laura Martinez", "44555666");

        // establecer relación bidireccional
        propietario.setComputadora(pc);

        pc.mostrarInfo();
    }
    
}
