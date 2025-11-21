package ej7;

public class MainEj7 {

    public static void main(String[] args) {

        // Crear motor (agregación)
        Motor motor = new Motor("2.0 Turbo", "MSN-88321");

        // Crear vehículo
        Vehiculo vehiculo = new Vehiculo("ABC123", "Toyota Corolla", motor);

        // Crear conductor
        Conductor conductor = new Conductor("Valentín Rodriguez", "L-459223");

        // Asociación bidireccional
        vehiculo.setConductor(conductor);

        // Mostrar datos
        System.out.println("=== Vehículo ===");
        System.out.println(vehiculo);

        System.out.println("\n=== Conductor ===");
        System.out.println(conductor);

        System.out.println("\nMotor del vehículo: " + vehiculo.getMotor());
    }
}
