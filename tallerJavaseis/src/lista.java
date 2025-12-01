import java.util.Scanner;

public class lista {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int cantidad;
        String nombre;
        String estado;

        System.out.print("Ingrese la cantidad de estudiantes: ");
        cantidad = input.nextInt();
        input.nextLine(); // limpiar buffer

        String[] estudiantes = new String[cantidad];
        String[] asistencia = new String[cantidad];

        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingrese el nombre del estudiante " + (i + 1) + ": ");
            nombre = input.nextLine();

            System.out.print("Está presente o ausente? (Presente/Ausente): ");
            estado = input.nextLine();

            estudiantes[i] = nombre;
            asistencia[i] = estado;
        }

        System.out.println("\n--- LISTA DE PRESENTES ---");
        for (int i = 0; i < cantidad; i++) {
            if (asistencia[i].equalsIgnoreCase("Presente")) {
                System.out.println(estudiantes[i]);
            }
        }

        System.out.println("\n--- LISTA DE AUSENTES ---");
        for (int i = 0; i < cantidad; i++) {
            if (asistencia[i].equalsIgnoreCase("Ausente")) {
                System.out.println(estudiantes[i]);
            }
        }
    }
}
