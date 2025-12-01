import java.util.Scanner;

public class cajero {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int opcion;
        int saldo = 1000;
        int retiro;
        int deposito;
        boolean seguir = true;

        do {
            System.out.println("\n--- CAJERO AUTOMÁTICO ---");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Depositar dinero");
            System.out.println("4. Salir");
            System.out.print("Elija una opción: ");
            opcion = input.nextInt();

            if (opcion == 1) {
                System.out.println("Su saldo actual es: $" + saldo);

            } else if (opcion == 2) {
                System.out.print("Ingrese la cantidad a retirar: ");
                retiro = input.nextInt();

                if (retiro <= saldo && retiro > 0) {
                    saldo = saldo - retiro;
                    System.out.println("Retiro exitoso. Nuevo saldo: $" + saldo);
                } else {
                    System.out.println("No tiene suficiente saldo o el monto es inválido.");
                }

            } else if (opcion == 3) {
                System.out.print("Ingrese la cantidad a depositar: ");
                deposito = input.nextInt();

                if (deposito > 0) {
                    saldo = saldo + deposito;
                    System.out.println("Depósito exitoso. Nuevo saldo: $" + saldo);
                } else {
                    System.out.println("Monto inválido.");
                }

            } else if (opcion == 4) {
                System.out.println("Saliendo del cajero...");
                seguir = false;

            } else {
                System.out.println("Opción no válida.");
            }

        } while (seguir);

        System.out.println("Gracias por usar el cajero.");
    }
}


