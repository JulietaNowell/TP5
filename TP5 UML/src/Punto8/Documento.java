/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Punto8;

/**
 *
 * @author jnowell
 */
public class Documento {
    private String titulo;
    private String contenido;
    private FirmaDigital firma; // composición

    public Documento(String titulo, String contenido, String codigoHash, String fecha, Usuario usuario) {
        this.titulo = titulo;
        this.contenido = contenido;
        // composición: se crea la firma digital dentro del documento
        this.firma = new FirmaDigital(codigoHash, fecha, usuario);
    }

    public String getTitulo() {
        return titulo;
    }

    public String getContenido() {
        return contenido;
    }

    public FirmaDigital getFirma() {
        return firma;
    }

    public void mostrarInfo() {
        System.out.println("Documento: " + titulo);
        System.out.println("Contenido: " + contenido);
        System.out.println("Firma Hash: " + firma.getCodigoHash() + " - Fecha: " + firma.getFecha());
        System.out.println("Usuario: " + firma.getUsuario().getNombre() + " - Email: " + firma.getUsuario().getEmail());
    }
}
