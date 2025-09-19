/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Punto4;

/**
 *
 * @author jnowell
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Banco banco = new Banco("Banco Nacion", "30-50000000-1");
        TarjetaDeCredito tarjeta = new TarjetaDeCredito("1234-5678-9876-5432", "12/28", banco);
        Cliente cliente = new Cliente("Maria Gonzalez", "11222333");

        // establecer relación bidireccional
        cliente.setTarjeta(tarjeta);

        tarjeta.mostrarInfo();
    }
    
}
