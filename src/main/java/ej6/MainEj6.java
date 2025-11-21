package ej6;

public class MainEj6 {

    public static void main(String[] args) {

        Cliente cliente = new Cliente("Valentín Rodriguez", "351-555111");
        Mesa mesa = new Mesa(12, 4);

        Reserva reserva = new Reserva("2025-12-01", "21:30", cliente, mesa);

        System.out.println("=== Reserva ===");
        System.out.println(reserva);

        System.out.println("\nCliente:");
        System.out.println(reserva.getCliente());

        System.out.println("\nMesa asignada:");
        System.out.println(reserva.getMesa());
    }
}
