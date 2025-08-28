import java.util.Scanner;

public class ProblemThree {
    public static Scanner scanner = new Scanner(System.in);

    public static int getIntInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextInt();
    }
    public static void main(String[] args) {
        int myRandomNumber = 46;
        int userInput = getIntInput("Guess the number between 1 and 100: ");
        if (userInput > myRandomNumber && userInput <= 100){
            System.out.println("Too high!");
            }

            else if (userInput > 100 || userInput < 0){
                System.out.println("Not in the treshold of 0-100, please try again");
            }

            else if (userInput == myRandomNumber){
                System.out.println("Correct!");
            }

            else{
                System.out.println("Too low!");
            }
            
        while(userInput != myRandomNumber){
            userInput = getIntInput("Guess the number between 1 and 100: ");
            if (userInput > myRandomNumber && userInput <= 100){
            System.out.println("Too high!");
            }

            else if (userInput > 100 || userInput < 0){
                System.out.println("Not in the treshold of 0-100, please try again");
            }

            else if (userInput == myRandomNumber){
                System.out.println("Correct!");
            }

            else{
                System.out.println("Too low!");
            }
        }
       
    }
}
