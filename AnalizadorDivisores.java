import java.util.Scanner;

public class AnalizadorDivisores {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = -1;
        while (n <= 1) {
            System.out.print("Ingrese un número entero (> 1): ");
            n = sc.nextInt();
        }

        int total = 0;
        String divisores = "";

        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                divisores += i + " ";
                total++;
            }
        }

        String clasificacion;
        if (total == 2) {
            clasificacion = "Número primo";
        } else {
            clasificacion = "Número compuesto";
        }

        System.out.println("Divisores de " + n + ": " + divisores.trim());
        System.out.println("Total de divisores: " + total
                + " | Clasificación: " + clasificacion);
        sc.close();
    }
}
