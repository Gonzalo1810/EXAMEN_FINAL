import java.util.Scanner;

public class FibonacciPares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = -1;
        while (n < 2) {
            System.out.print("Cantidad de términos (N >= 2): ");
            n = sc.nextInt();
        }

        long a = 0;
        long b = 1;
        long sumaPares = 0;
        String serie = "";

        for (int i = 1; i <= n; i++) {
            serie += a + " ";
            if (a % 2 == 0) {
                sumaPares += a;
            }
            long siguiente = a + b;
            a = b;
            b = siguiente;
        }

        System.out.println("Serie: " + serie.trim());
        System.out.println("Suma de términos pares: " + sumaPares);
        sc.close();
    }
}
