/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej14;

public class MainEj14 {
    public static void main(String[] args) {
        Proyecto proyecto = new Proyecto("Video Presentación TPI", 12);

        EditorVideo editor = new EditorVideo();
        editor.exportar("MP4", proyecto);
    }
}
