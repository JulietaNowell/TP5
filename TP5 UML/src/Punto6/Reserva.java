/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Punto6;

/**
 *
 * @author jnowell
 */
public class Reserva {
    private String fecha;
    private String hora;
    private Cliente cliente; // asociación unidireccional
    private Mesa mesa;       // agregación

    public Reserva(String fecha, String hora, Cliente cliente, Mesa mesa) {
        this.fecha = fecha;
        this.hora = hora;
        this.cliente = cliente;
        this.mesa = mesa;
    }

    public void mostrarInfo() {
        System.out.println("Reserva: " + fecha + " a las " + hora);
        System.out.println("Cliente: " + cliente.getNombre() + " - Tel: " + cliente.getTelefono());
        System.out.println("Mesa Numero: " + mesa.getNumero() + " - Capacidad: " + mesa.getCapacidad());
    }
}
