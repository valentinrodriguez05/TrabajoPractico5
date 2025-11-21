package ej9;

public class MainEj9 {
    public static void main(String[] args) {

        Paciente paciente = new Paciente("Valentín Rodriguez", "OSDE");
        Profesional profesional = new Profesional("Dra. Gómez", "Cardiología");

        CitaMedica cita = new CitaMedica("2025-11-30", "15:00", paciente, profesional);

        System.out.println("=== Cita Médica ===");
        System.out.println(cita);

        System.out.println("\nPaciente:");
        System.out.println(paciente);

        System.out.println("\nProfesional:");
        System.out.println(profesional);
    }
}

