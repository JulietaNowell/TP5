/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Punto7;

/**
 *
 * @author jnowell
 */
public class Vehiculo {
    private String patente;
    private String modelo;
    private Motor motor;        // agregación
    private Conductor conductor; // asociación bidireccional

    public Vehiculo(String patente, String modelo, Motor motor) {
        this.patente = patente;
        this.modelo = modelo;
        this.motor = motor;
    }

    public void setConductor(Conductor conductor) {
        this.conductor = conductor;
        if (conductor != null && conductor.getVehiculo() != this) {
            conductor.setVehiculo(this);
        }
    }

    public String getPatente() {
        return patente;
    }

    public String getModelo() {
        return modelo;
    }

    public Motor getMotor() {
        return motor;
    }

    public Conductor getConductor() {
        return conductor;
    }

    public void mostrarInfo() {
        System.out.println("Vehiculo: " + modelo + " - Patente: " + patente);
        System.out.println("Motor: " + motor.getTipo() + " - Serie: " + motor.getNumeroSerie());
        if (conductor != null) {
            System.out.println("Conductor: " + conductor.getNombre() + " - Licencia: " + conductor.getLicencia());
        }
    }
}
