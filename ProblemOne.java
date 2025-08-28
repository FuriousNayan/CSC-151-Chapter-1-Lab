import java.util.Scanner;

public class ProblemOne {
    public static Scanner scanner = new Scanner(System.in);

    public static int getIntInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextInt();
    }

    public static void main(String[] args) {
        int fahrenheit = getIntInput("Enter temperature in Fahrenheit: ");
        double celcius = ((fahrenheit - 32) * 5/9.0);
        System.out.println(fahrenheit + "°F is equal to " + ((Math.round(celcius * 100.0) / 100.0) + "°C"));
    }
}

