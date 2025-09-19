/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Punto1;

/**
 *
 * @author jnowell
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Titular titular = new Titular("Ana Lopez", "12345678");
        Pasaporte pasaporte = new Pasaporte("A123456", "2025-01-01", "ana.jpg", "jpg");

        // establecemos la relación bidireccional
        titular.setPasaporte(pasaporte);

        System.out.println("Titular: " + titular.getNombre() + " - DNI: " + titular.getDni());
        System.out.println("Pasaporte: " + pasaporte.getNumero() + " - Fecha Emision: " + pasaporte.getFechaEmision());
        System.out.println("Foto: " + pasaporte.getFoto().getImagen() + " (" + pasaporte.getFoto().getFormato() + ")"); 
    }
    
}
