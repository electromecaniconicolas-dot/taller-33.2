import java.util.Scanner;

public class promedio {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int cantidad;
        double nota;
        double suma = 0;
        double promedio;

        System.out.print("¿Cuántas calificaciones va a ingresar? ");
        cantidad = input.nextInt();

        for (int i = 1; i <= cantidad; i++) {
            System.out.print("Ingrese la calificación " + i + ": ");
            nota = input.nextDouble();

            suma = suma + nota;
        }

        promedio = suma / cantidad;

        System.out.println("\nEl promedio es: " + promedio);

        if (promedio < 6) {
            System.out.println("Estado: Reprobado");
        } else if (promedio >= 6 && promedio < 8) {
            System.out.println("Estado: Aprobado");
        } else {
            System.out.println("Estado: Excelente");
        }
    }
}

