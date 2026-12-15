import java.util.Scanner;

public class EuclidesMcd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = -1;
        while (a <= 0) {
            System.out.print("Primer número: ");
            a = sc.nextInt();
        }

        int b = -1;
        while (b <= 0) {
            System.out.print("Segundo número: ");
            b = sc.nextInt();
        }

        // Algoritmo de Euclides: A pasa a ser B y B pasa a ser A % B
        while (b != 0) {
            int residuo = a % b;
            a = b;
            b = residuo;
        }

        System.out.println("El Máximo Común Divisor (MCD) es: " + a);
        sc.close();
    }
}
