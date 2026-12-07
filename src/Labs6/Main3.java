package Labs6;

import java.util.Locale;
import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);
        double a = scanner.nextDouble();

        double left = 1.0;
        double right = Math.sqrt(a) + 1.0;
        double epsilon = 0.00000001;

        while (right - left > epsilon) {
            double mid = left + (right - left) / 2.0;
            double value = mid * mid - mid + Math.sqrt(mid);

            if (value < a) {
                left = mid;
            } else {
                right = mid;
            }
        }

        double answer = left + (right - left) / 2.0;
        System.out.printf(Locale.US, "%.6f%n", answer);
    }
}