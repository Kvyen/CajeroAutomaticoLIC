import java.util.Scanner;

public class CajeroAutomatico {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldo = 0.0;
        int opcion;

        do {
            System.out.println("\n===== Cajero Automático =====");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Tu saldo actual es: $" + saldo);
                    break;

                case 2:
                    System.out.print("¿Cuánto deseas depositar?: $");
                    double deposito = sc.nextDouble();
                    if (deposito > 0) {
                        saldo += deposito;
                        System.out.println("Depósito exitoso. Nuevo saldo: $" + saldo);
                    } else {
                        System.out.println("Cantidad inválida.");
                    }
                    break;

                case 3:
                    System.out.print("¿Cuánto deseas retirar?: $");
                    double retiro = sc.nextDouble();
                    if (retiro > 0) {
                        if (retiro <= saldo) {
                            saldo -= retiro;
                            System.out.println("Retiro exitoso. Nuevo saldo: $" + saldo);
                        } else {
                            System.out.println("Fondos insuficientes. Tu saldo es: $" + saldo);
                        }
                    } else {
                        System.out.println("Cantidad inválida.");
                    }
                    break;

                case 4:
                    System.out.println("Gracias por usar el cajero automático. ¡Hasta pronto!");
                    break;

                default:
                    System.out.println("Opción no válida. Intenta nuevamente.");
            }

        } while (opcion != 4);

        sc.close();
    }
}
