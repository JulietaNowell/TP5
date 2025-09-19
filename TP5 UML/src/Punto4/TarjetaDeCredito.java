/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Punto4;

/**
 *
 * @author jnowell
 */
public class TarjetaDeCredito {
     private String numero;
    private String fechaVencimiento;
    private Banco banco;       // agregación
    private Cliente cliente;   // asociación bidireccional

    public TarjetaDeCredito(String numero, String fechaVencimiento, Banco banco) {
        this.numero = numero;
        this.fechaVencimiento = fechaVencimiento;
        this.banco = banco; // se pasa desde fuera (agregación)
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
        if (cliente != null && cliente.getTarjeta() != this) {
            cliente.setTarjeta(this);
        }
    }

    public String getNumero() {
        return numero;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public Banco getBanco() {
        return banco;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void mostrarInfo() {
        System.out.println("Tarjeta Numero: " + numero + " - Vence: " + fechaVencimiento);
        System.out.println("Banco: " + banco.getNombre() + " - CUIT: " + banco.getCuit());
        if (cliente != null) {
            System.out.println("Cliente: " + cliente.getNombre() + " - DNI: " + cliente.getDni());
        }
    }
}
