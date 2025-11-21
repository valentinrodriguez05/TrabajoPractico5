package ej5;

public class MainEj5 {

    public static void main(String[] args) {

        // Crear propietario
        Propietario propietario = new Propietario("Valentín Rodriguez", "43523626");

        // Crear computadora (crea su propia PlacaMadre → composición)
        Computadora compu = new Computadora(
                "ASUS",
                "SN-001234",
                "ROG STRIX B550",
                "AMD B550"
        );

        // Asociación bidireccional
        compu.setPropietario(propietario);

        // Mostrar datos
        System.out.println("=== Computadora ===");
        System.out.println(compu);

        System.out.println("\n=== Propietario ===");
        System.out.println(propietario);
    }
}
