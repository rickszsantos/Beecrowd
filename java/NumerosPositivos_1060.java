import java.util.Scanner;
import java.util.Locale;

public class NumerosPositivos_1060 {
    public static void main (String args[]) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        int cont = 0;

        for (int i = 0; i <= 5; i++) {

            double x = sc.nextDouble();
            if (x >= 0) {
                cont++;
            }
        }

        System.out.println(cont + " valores positivos");

    }
}
