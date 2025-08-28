import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("You have temperature in? 1. Celsius  2. Fahrenheit => ");
        int type = sc.nextInt();

        switch(type) {
            case 1:
                System.out.print("Enter temperature in Celsius: ");
                double cel = sc.nextDouble();
                double fahrenheit = (cel * 9/5) + 32;
                System.out.printf("%.2f°C = %.2f°F\n", cel, fahrenheit);
                break;

            case 2:
                System.out.print("Enter temperature in Fahrenheit: ");
                double fahr = sc.nextDouble();
                double celsius = (fahr - 32) * 5/9;
                System.out.printf("%.2f°F = %.2f°C\n", fahr, celsius);
                break;

            default:
                System.out.println("Invalid choice. Please enter 1 or 2.");
        }

        sc.close();
    }
}
