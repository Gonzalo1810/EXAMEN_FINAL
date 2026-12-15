import java.util.Scanner;

public class ConjeturaCollatz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = -1;
        while (n <= 1) {
            System.out.print("Número inicial (N > 1): ");
            n = sc.nextLong();
        }

        String secuencia = "" + n;
        int pasos = 0;

        while (n != 1) {
            if (n % 2 == 0) {
                n = n / 2;
            } else {
                n = 3 * n + 1;
            }
            secuencia += " -> " + n;
            pasos++;
        }

        System.out.println("Secuencia: " + secuencia);
        System.out.println("Total de pasos: " + pasos);
        sc.close();
    }
}
