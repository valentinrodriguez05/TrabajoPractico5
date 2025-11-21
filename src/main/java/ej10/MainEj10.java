package ej10;

public class MainEj10 {

    public static void main(String[] args) {
        Titular titular = new Titular("Valentín Rodriguez", "43523626");

        CuentaBancaria cuenta = new CuentaBancaria(
                "00012345000987654321",
                125000.55,
                "SEG-9087",
                "2025-11-10"
        );

        cuenta.setTitular(titular);

        System.out.println("=== Cuenta Bancaria ===");
        System.out.println(cuenta);

        System.out.println("\n=== Titular ===");
        System.out.println(titular);

        System.out.println("\nClave de Seguridad:");
        System.out.println(cuenta.getClaveSeguridad());
    }
}
