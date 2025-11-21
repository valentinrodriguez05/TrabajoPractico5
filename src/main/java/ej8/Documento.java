package ej8;

public class Documento {

    private String titulo;
    private String contenido;

    private FirmaDigital firma;  // composición

    public Documento(String titulo, String contenido,
                     String codigoHash, String fecha, Usuario usuario) {

        this.titulo = titulo;
        this.contenido = contenido;

        // COMPOSICIÓN → Documento crea su propia FirmaDigital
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

    @Override
    public String toString() {
        return "Documento{" +
                "titulo='" + titulo + '\'' +
                ", contenido='" + contenido + '\'' +
                ", firma=" + firma +
                '}';
    }
}
