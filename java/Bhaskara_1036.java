import java.util.Scanner;
import java.util.Locale;

public class Bhaskara_1036 {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            sc.useLocale(Locale.US);

            double a = sc.nextDouble();
            double b = sc.nextDouble();
            double c = sc.nextDouble();

            double delta = b * b - 4 * a * c;

            if (a == 0) {
                System.out.println("Impossivel calcular");
            } else if (delta < 0) {
                System.out.println("Impossivel calcular");
            } else {
                double r1 = (-b + Math.sqrt(delta)) / (2 * a);
                double r2 = (-b - Math.sqrt(delta)) / (2 * a);
                System.out.printf(Locale.US, "R1 = %.5f%n", r1);
                System.out.printf(Locale.US, "R2 = %.5f%n", r2);
            }
    }

}

