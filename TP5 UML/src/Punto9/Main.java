/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Punto9;

/**
 *
 * @author jnowell
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Paciente paciente = new Paciente("Juan Torres", "OSDE");
        Profesional profesional = new Profesional("Dra. Maria Lopez", "Cardiologia");

        CitaMedica cita = new CitaMedica("2025-09-22", "10:30", paciente, profesional);

        cita.mostrarInfo();
    }
    
}
