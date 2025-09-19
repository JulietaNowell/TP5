/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Punto2;

/**
 *
 * @author jnowell
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Bateria bateria = new Bateria("Samsung-4500", 4500);
        Celular celular = new Celular("123456789", "Samsung", "Galaxy S21", bateria);
        Usuario usuario = new Usuario("Carlos Perez", "98765432");

        // establecemos relación bidireccional
        usuario.setCelular(celular);

        System.out.println("Usuario: " + usuario.getNombre() + " - DNI: " + usuario.getDni());
        System.out.println("Celular: " + celular.getMarca() + " " + celular.getModelo() + " - IMEI: " + celular.getImei());
        System.out.println("Bateria: " + celular.getBateria().getModelo() + " - Capacidad: " + celular.getBateria().getCapacidad() + "mAh");

    }
    
}
