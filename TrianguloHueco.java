import java.util.Scanner;

public class TrianguloHueco {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = -1;
        while (n < 4) {
            System.out.print("Ingrese la altura (N >= 4): ");
            n = sc.nextInt();
        }

        for (int fila = 1; fila <= n; fila++) {
            for (int col = 1; col <= fila; col++) {
                // borde izquierdo, hipotenusa (col == fila) y base (última fila)
                if (col == 1 || col == fila || fila == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}
