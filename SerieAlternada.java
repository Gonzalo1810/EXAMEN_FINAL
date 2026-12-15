import java.util.Scanner;

public class SerieAlternada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = -1;
        while (n < 1) {
            System.out.print("Ingrese la cantidad de términos (N): ");
            n = sc.nextInt();
        }

        long suma = 0;
        String desarrollo = "";

        for (int i = 1; i <= n; i++) {
            long termino = (long) i * i;
            String signo;

            if (i % 2 == 1) {          // posición impar: se suma
                suma += termino;
                signo = "+";
            } else {                   // posición par: se resta
                suma -= termino;
                signo = "-";
            }

            if (i == 1) {
                desarrollo += signo + termino;
            } else {
                desarrollo += " " + signo + " " + termino;
            }
        }

        System.out.println("Desarrollo: " + desarrollo);
        System.out.println("Resultado total de la serie: " + suma);
        sc.close();
    }
}
