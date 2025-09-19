/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Punto12;

/**
 *
 * @author jnowell
 */
public class Calculadora {
    public void calcular(Impuesto impuesto) {
        System.out.println("Calculando impuesto para " +
            impuesto.getContribuyente().getNombre() +
            " (CUIL: " + impuesto.getContribuyente().getCuil() + ")");
        System.out.println("Monto del impuesto: $" + impuesto.getMonto());
    }
}
