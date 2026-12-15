import java.util.Scanner;

public class AnalizadorCifras {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = -1;
        while (n <= 0) {
            System.out.print("Ingrese un entero positivo: ");
            n = sc.nextLong();
        }

        int pares = 0;
        int impares = 0;
        int mayor = 0;

        while (n > 0) {
            int digito = (int) (n % 10);   // última cifra

            if (digito % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
            if (digito > mayor) {
                mayor = digito;
            }
            n = n / 10;                    // se elimina la última cifra
        }

        System.out.println("Dígitos pares: " + pares
                + " | Dígitos impares: " + impares
                + " | Dígito mayor: " + mayor);
        sc.close();
    }
}
