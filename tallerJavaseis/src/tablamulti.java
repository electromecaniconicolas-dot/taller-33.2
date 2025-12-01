import java.util.Scanner;

public class tablamulti {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int numero;
        int i = 1;

        System.out.print("Ingrese un número del 1 al 10: ");
        numero = input.nextInt();

        // Validación básica
        while (numero < 1 || numero > 10) {
            System.out.println("Número inválido. Intente de nuevo.");
            System.out.print("Ingrese un número del 1 al 10: ");
            numero = input.nextInt();
        }

        System.out.println("\nTabla de multiplicar del " + numero);

        while (i <= 10) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
            i = i + 1;
        }
    }
}
