package Lab3;   // IMPORTANT: Must match your package exactly!

import java.util.Scanner;

public class TemperatureConversion {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of cities: ");
        int n = sc.nextInt();

        double[] celsius = new double[n];
        double[] fahrenheit = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter temperature of city " + (i + 1) + " in Celsius: ");
            celsius[i] = sc.nextDouble();

            fahrenheit[i] = (celsius[i] * 9 / 5) + 32;
        }

        System.out.println("\n--- Temperature Conversion Results ---");
        for (int i = 0; i < n; i++) {
            System.out.println("City " + (i + 1) +
                    ": " + celsius[i] + "°C = " + fahrenheit[i] + "°F");
        }
    }
}
