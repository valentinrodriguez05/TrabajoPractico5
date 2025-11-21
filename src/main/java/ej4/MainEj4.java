package ej4;

public class MainEj4 {

    public static void main(String[] args) {

        // Crear el banco
        Banco banco = new Banco("Banco Nación", "30-54344321-9");

        // Crear la tarjeta (agregación)
        TarjetaDeCredito tarjeta = new TarjetaDeCredito("1234 5678 9999 0000", "12/28", banco);

        // Crear el cliente
        Cliente cliente = new Cliente("Valentín Rodriguez", "43523626");

        // Asociación bidireccional
        tarjeta.setCliente(cliente);

        // Mostrar datos
        System.out.println("=== Tarjeta ===");
        System.out.println(tarjeta);

        System.out.println("\n=== Cliente ===");
        System.out.println(cliente);

        System.out.println("\nBanco de la tarjeta: " + tarjeta.getBanco().getNombre());
    }
}
