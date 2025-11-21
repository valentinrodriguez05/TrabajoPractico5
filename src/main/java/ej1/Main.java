/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej1;

/**
 *
 * @author valen
 */
public class Main {
    public static void main(String[] args) {
        Pasaporte p = new Pasaporte("X123456", "2025-10-01", "foto_ana.png", "PNG");
        Titular ana = new Titular("Ana López", "43523626");
        p.setTitular(ana);

        System.out.println(ana.getNombre() + " → Pasaporte " + ana.getPasaporte().getNumero());
        System.out.println("Foto: " + p.getFoto().getImagen() + " (" + p.getFoto().getFormato() + ")");
    }
}

