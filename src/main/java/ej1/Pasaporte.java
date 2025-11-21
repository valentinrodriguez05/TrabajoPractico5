/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej1;

/**
 *
 * @author valen
 */
public class Pasaporte {
    private String numero;
    private String fechaEmision;
    // Composición: se crea internamente
    private Foto foto;
    // Asociación bidireccional
    private Titular titular;

    // Para composición: recibo datos primitivos de Foto y la creo adentro
    public Pasaporte(String numero, String fechaEmision, String imagen, String formato) {
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.foto = new Foto(imagen, formato); // composición
    }

    public void setTitular(Titular t) {
        this.titular = t;
        if (t != null && t.getPasaporte() != this) {
            t.setPasaporte(this); // sincroniza
        }
    }

    public String getNumero() { return numero; }
    public String getFechaEmision() { return fechaEmision; }
    public Foto getFoto() { return foto; }
    public Titular getTitular() { return titular; }
}

