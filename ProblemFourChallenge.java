import java.util.Scanner;

public class ProblemFourChallenge {
    public static Scanner scanner = new Scanner(System.in);

    public static int getIntInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextInt();
    }

    public static String getInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public static void main(String[] args) {
        String questionOne = getInput("What is the capital of France?: ");
        System.out.println("Your answer: " + questionOne);
        if (questionOne.equals("Paris")){
            System.out.println("Correct!");
        }
        else{
            System.out.println("Wrong");
        }


        int questionTwo = getIntInput("What is 2 + 2?: ");
        System.out.println("Your Answer: " + questionTwo);
        if (questionTwo == 4){
            System.out.println("Correct!");
        }
        else{
            System.out.println("Wrong");
        }

        scanner.nextLine();

        String questionThree = getInput("What language are we learning?: ");
        System.out.println("Your Answer: " + questionThree);
        if (questionThree.equals("Java")){
            System.out.println("Correct!");
        }
        else{
            System.out.println("Wrong");
        }
    }
       
}
