/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Punto8;

/**
 *
 * @author jnowell
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Usuario usuario = new Usuario("Sofia Perez", "sofia.perez@mail.com");
        Documento documento = new Documento("Contrato", "Contenido del contrato...", "ABC123HASH", "2025-09-18", usuario);

        documento.mostrarInfo();
    }
    
}
