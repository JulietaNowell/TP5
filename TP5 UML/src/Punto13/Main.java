/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Punto13;

/**
 *
 * @author jnowell
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Usuario usuario = new Usuario("Martin Gomez", "martin.gomez@mail.com");
        GeneradorQR generador = new GeneradorQR();

        // dependencia de creación
        generador.generar("QR-2025-XYZ", usuario);
    }
    
}
