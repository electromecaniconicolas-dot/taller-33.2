
import java.util.Scanner;

public class claculadorades {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double precio;
        double descuento;
        double precioFinal;

        System.out.print("Ingrese el precio del producto: ");
        precio = input.nextDouble();

        System.out.println("\n--- DESCUENTOS ---");

        for (int i = 10; i <= 50; i = i + 10) {
            descuento = precio * i / 100;
            precioFinal = precio - descuento;

            System.out.println("Descuento " + i + "% : $" + precioFinal);
        }
    }
}
