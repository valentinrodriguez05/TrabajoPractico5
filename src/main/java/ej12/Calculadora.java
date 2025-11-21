/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej12;

public class Calculadora {

    // Dependencia de uso: usa Impuesto como parámetro, no lo guarda como atributo
    public void calcular(Impuesto impuesto) {
        double montoOriginal = impuesto.getMonto();
        double montoConRecargo = montoOriginal * 1.10; // Ejemplo: recargo del 10%

        System.out.println("Calculando impuesto para: " +
                impuesto.getContribuyente().getNombre());
        System.out.println("CUIL: " + impuesto.getContribuyente().getCuil());
        System.out.println("Monto original: " + montoOriginal);
        System.out.println("Monto con recargo (10%): " + montoConRecargo);
    }
}
