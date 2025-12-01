import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int opcion;
        int total = 0;
        int pago;
        boolean seguir = true;

        do {
            System.out.println("\n ----- MENU -----");
            System.out.println("1. Hamburguesa : $50");
            System.out.println("2. Papas Fritas : $30");
            System.out.println("3. Refresco : $20");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            opcion = input.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Agregaste Hamburguesa");
                    total = total + 50;
                    break;
                case 2:
                    System.out.println("Agregaste Papas Fritas");
                    total = total + 30;
                    break;
                case 3:
                    System.out.println("Agregaste Refresco");
                    total = total + 20;
                    break;
                case 4:
                    seguir = false;
                    break;
                default:
                    System.out.println("Opción no válida");
                    break;
            }

            if (opcion != 4) {
                System.out.println("Total por ahora: $" + total);
            }

        } while (seguir);

        System.out.println("\nTotal a pagar: $" + total);
        System.out.print("Ingrese el pago: ");
        pago = input.nextInt();

        if (pago > total) {
            int cambio = pago - total;
            System.out.println("Su cambio es: $" + cambio);
        } else if (pago == total) {
            System.out.println("Pago exacto. Gracias!");
        } else {
            System.out.println("Pago insuficiente. Falta: $" + (total - pago));
        }
    }
}
