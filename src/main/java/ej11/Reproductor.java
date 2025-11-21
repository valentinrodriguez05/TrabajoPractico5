package ej11;


public class Reproductor {

    // Dependencia de uso: usa Cancion como parámetro, no la guarda como atributo
    public void reproducir(Cancion cancion) {
        System.out.println("Reproduciendo: " + cancion.getTitulo() +
                " - " + cancion.getArtista().getNombre());
    }
}
