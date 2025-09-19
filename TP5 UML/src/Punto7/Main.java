/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Punto7;

/**
 *
 * @author jnowell
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Motor motor = new Motor("V8", "MTR-98765");
        Vehiculo vehiculo = new Vehiculo("AB123CD", "Ford Mustang", motor);
        Conductor conductor = new Conductor("Diego Lopez", "LIC-556677");

        // establecer relación bidireccional
        conductor.setVehiculo(vehiculo);

        vehiculo.mostrarInfo();
    }
    
}
