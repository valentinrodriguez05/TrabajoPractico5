package ej11;




public class MainEj11 {
    public static void main(String[] args) {
        Artista artista = new Artista("Daft Punk", "Electrónica");
        Cancion cancion = new Cancion("One More Time", artista);

        Reproductor reproductor = new Reproductor();
        reproductor.reproducir(cancion);
    }
}
