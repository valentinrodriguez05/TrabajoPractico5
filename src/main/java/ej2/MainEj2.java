package ej2;

public class MainEj2 {

    public static void main(String[] args) {

        // 1) Creo la batería (puede existir sola)
        Bateria bateria = new Bateria("BAT-5000", 5000);

        // 2) Creo el celular y le agrego la batería (agregación)
        Celular celular = new Celular("123456789012345", "Samsung", "A54", bateria);

        // 3) Creo el usuario
        Usuario usuario = new Usuario("Valentín Rodriguez", "43523626");

        // 4) Establezco la asociación bidireccional
        celular.setUsuario(usuario);
        // Gracias a la lógica de los setters, usuario.setCelular(celular)
        // se llama automáticamente si hace falta.

        // 5) Mostrar por consola
        System.out.println("=== Datos del celular ===");
        System.out.println(celular);

        System.out.println("\n=== Datos del usuario ===");
        System.out.println(usuario);
        System.out.println("Celular del usuario: " +
                usuario.getCelular().getMarca() + " " +
                usuario.getCelular().getModelo());
    }
}
