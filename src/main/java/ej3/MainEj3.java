package ej3;

public class MainEj3 {

    public static void main(String[] args) {

        // Creo autor y editorial (pueden existir por sí mismos)
        Autor autor = new Autor("Gabriel García Márquez", "Colombiana");
        Editorial editorial = new Editorial("Sudamericana", "Av. Siempre Viva 123");

        // Creo un libro que los utiliza
        Libro libro = new Libro("Cien años de soledad", "978-0307474728", autor, editorial);

        System.out.println("=== Datos del libro ===");
        System.out.println(libro);

        System.out.println("\n=== Autor del libro ===");
        System.out.println(libro.getAutor());

        System.out.println("\n=== Editorial del libro ===");
        System.out.println(libro.getEditorial());
    }
}
