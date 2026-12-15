import java.util.Locale;
import java.util.Scanner;

public class CajaRegistradora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        double subtotal = 0;

        System.out.print("Precio producto (0 para salir): ");
        double precio = sc.nextDouble();

        while (precio != 0) {
            if (precio < 0) {
                System.out.println("El precio no puede ser negativo.");
            } else {
                System.out.print("Cantidad: ");
                int cantidad = sc.nextInt();

                if (cantidad <= 0) {
                    System.out.println("La cantidad debe ser mayor que 0.");
                } else {
                    subtotal += precio * cantidad;
                }
            }
            System.out.print("Precio producto (0 para salir): ");
            precio = sc.nextDouble();
        }

        double descuento = 0;
        if (subtotal > 200) {
            descuento = subtotal * 0.10;
        }
        double total = subtotal - descuento;

        System.out.printf(Locale.US,
            "Subtotal: S/ %.2f | Descuento (10%%): S/ %.2f | Total a pagar: S/ %.2f%n",
            subtotal, descuento, total);
        sc.close();
    }
}
