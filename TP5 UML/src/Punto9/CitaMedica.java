/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Punto9;

/**
 *
 * @author jnowell
 */
public class CitaMedica {
    private String fecha;
    private String hora;
    private Paciente paciente;
    private Profesional profesional;

    public CitaMedica(String fecha, String hora, Paciente paciente, Profesional profesional) {
        this.fecha = fecha;
        this.hora = hora;
        this.paciente = paciente;
        this.profesional = profesional;
    }

    public void mostrarInfo() {
        System.out.println("Cita Medica: " + fecha + " a las " + hora);
        System.out.println("Paciente: " + paciente.getNombre() + " - Obra Social: " + paciente.getObraSocial());
        System.out.println("Profesional: " + profesional.getNombre() + " - Especialidad: " + profesional.getEspecialidad());
    }    
}
