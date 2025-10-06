import java.util.Scanner;

public class MyClass {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);  

        System.out.println("celsius to Fahrenheit converter:");
        System.out.println("enter 1 for Celsius → Fahrenheit");
        System.out.println("enter 2 for Fahrenheit → Celsius");

        int userInput = scanner.nextInt();

        
        while (userInput != 1 && userInput != 2) {
            System.out.println("invalid choice, please enter 1 or 2:");
            userInput = scanner.nextInt();
        }

        if (userInput == 1) {
            System.out.print("enter temperature in Celsius: ");
            double celsius = scanner.nextDouble();
            double fahrenheit = (celsius * 9/5) + 32;
            long roundedFahrenheit = Math.round(fahrenheit);
            System.out.println(celsius + " °C = " + roundedFahrenheit + " °F");
        } else {
            System.out.print("enter temperature in Fahrenheit: ");
            double fahrenheit = scanner.nextDouble();
            double celsius = (fahrenheit - 32) * 5/9;
            long roundedCelsius = Math.round(celsius);
            System.out.println(fahrenheit + " °F = " + roundedCelsius + " °C");
        }

        scanner.close();
    }
}
