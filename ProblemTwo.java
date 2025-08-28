import java.util.Scanner;

public class ProblemTwo {
    public static Scanner scanner = new Scanner(System.in);

    public static int getIntInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextInt();
    }

    public static void main(String[] args) {
        int testOne = getIntInput("Enter first test score: ");
        int testTwo = getIntInput("Enter first test score: ");
        int testThree = getIntInput("Enter first test score: ");

        double average = ((testOne + testTwo + testThree)/3);
        System.out.println("Your average is " + average);

        if (average >= 90){
            System.out.println("Your letter grade is: A");
        }
        else if (average < 90 && average >= 80){
             System.out.println("Your letter grade is: B");
        }
        else if (average < 80 && average >= 70){
             System.out.println("Your letter grade is: C");
        }
        else if (average < 70 && average >= 60){
             System.out.println("Your letter grade is: D");
        }
        else {
            System.out.println("Your letter grade is: F");
        }
    }
}
