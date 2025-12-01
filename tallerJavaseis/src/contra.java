import java.util.Random;
import java.util.Scanner;

public class contra {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        String letras = "abcdefghijklmnopqrstuvwxyz";
        String mayus = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String numeros = "0123456789";
        String especiales = "!@#$%&*?";

        String conjunto = letras + mayus + numeros + especiales;

        System.out.print("Ingrese la longitud de la contraseña: ");
        int longitud = input.nextInt();

        String contraseña = "";

        for (int i = 0; i < longitud; i++) {
            int posicion = random.nextInt(conjunto.length());
            char caracter = conjunto.charAt(posicion);
            contraseña = contraseña + caracter;
        }

        System.out.println("Contraseña generada: " + contraseña);
    }
}

