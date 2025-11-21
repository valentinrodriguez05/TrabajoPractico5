package ej8;

public class MainEj8 {

    public static void main(String[] args) {

        Usuario usuario = new Usuario("Valentín Rodriguez", "valen@mail.com");

        Documento doc = new Documento(
                "Contrato de Alquiler",
                "Contenido legal del contrato...",
                "HASH123ABC",
                "2025-11-19",
                usuario
        );

        System.out.println("=== Documento ===");
        System.out.println(doc);

        System.out.println("\n=== Firma Digital ===");
        System.out.println(doc.getFirma());

        System.out.println("\n=== Usuario Firmante ===");
        System.out.println(doc.getFirma().getUsuario());
    }
}
