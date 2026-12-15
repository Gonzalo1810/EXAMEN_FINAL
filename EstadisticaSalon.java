import java.util.Locale;
import java.util.Scanner;

public class EstadisticaSalon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);   // acepta decimales con punto (8.5)

        int n = -1;
        while (n < 1) {
            System.out.print("Cantidad de estudiantes: ");
            n = sc.nextInt();
        }

        double suma = 0;
        double mayor = 0;
        double menor = 20;
        int aprobados = 0;

        for (int i = 1; i <= n; i++) {
            double nota = -1;
            while (nota < 0 || nota > 20) {
                System.out.print("Nota estudiante " + i + " (0 a 20): ");
                nota = sc.nextDouble();
            }

            suma += nota;
            if (nota > mayor) {
                mayor = nota;
            }
            if (nota < menor) {
                menor = nota;
            }
            if (nota >= 10.5) {
                aprobados++;
            }
        }

        double promedio = suma / n;
        double porcentaje = aprobados * 100.0 / n;

        System.out.printf(Locale.US,
            "Promedio: %.2f | Mayor: %.2f | Menor: %.2f | Aprobados: %.1f%%%n",
            promedio, mayor, menor, porcentaje);
        sc.close();
    }
}
