/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Punto6;

/**
 *
 * @author jnowell
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Pedro Gomez", "221-5551234");
        Mesa mesa = new Mesa(7, 4);
        Reserva reserva = new Reserva("2025-09-20", "21:00", cliente, mesa);

        reserva.mostrarInfo();
    }
    
}
