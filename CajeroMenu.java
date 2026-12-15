import java.util.Locale;
import java.util.Scanner;

public class CajeroMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        double saldo = 1000.00;
        int operaciones = 0;   // depósitos y retiros exitosos
        int opcion = 0;

        while (opcion != 4) {
            System.out.println();
            System.out.println("===== CAJERO AUTOMÁTICO =====");
            System.out.println("[1] Consultar saldo");
            System.out.println("[2] Depositar dinero");
            System.out.println("[3] Retirar dinero");
            System.out.println("[4] Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                System.out.printf(Locale.US, "Saldo actual: S/ %.2f%n", saldo);

            } else if (opcion == 2) {
                System.out.print("Monto a depositar: ");
                double monto = sc.nextDouble();
                if (monto > 0) {
                    saldo += monto;
                    operaciones++;
                    System.out.println("Depósito exitoso.");
                } else {
                    System.out.println("Monto inválido.");
                }

            } else if (opcion == 3) {
                System.out.print("Monto a retirar: ");
                double monto = sc.nextDouble();
                if (monto <= 0) {
                    System.out.println("Monto inválido.");
                } else if (monto > saldo) {
                    System.out.println("Fondos insuficientes.");
                } else {
                    saldo -= monto;
                    operaciones++;
                    System.out.println("Retiro exitoso.");
                }

            } else if (opcion != 4) {
                System.out.println("Opción no válida.");
            }
        }

        System.out.printf(Locale.US,
            "Sesión finalizada. Operaciones: %d | Saldo final: S/ %.2f%n",
            operaciones, saldo);
        sc.close();
    }
}
