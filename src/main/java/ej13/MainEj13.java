/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej13;

public class MainEj13 {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("Valentín", "valentin@example.com");

        GeneradorQR generador = new GeneradorQR();
        generador.generar("https://utn.edu.ar/qr", usuario);
    }
}

