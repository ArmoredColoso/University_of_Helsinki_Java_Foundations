
import java.util.Scanner;

public class SumOfTwoNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Write your program here
        
        // Prompt the user to enter the first number
        System.out.println("Give the first number:");
        
        // Receive the String input for the 1st no. from the user, convert it into integer and store it in an int variable called firstNumber
        int firstNumber = Integer.valueOf(scanner.nextLine());
        
        // Prompt the user to enter the second number
        System.out.println("Give the second number:");
        
        // Receive the String input for the 2nd no. from the user, convert it into integer and store it in an int variable called secondNumber
        int secondNumber = Integer.valueOf(scanner.nextLine());
        
        // Print the sum of the numbers
        System.out.println("The sum of the numbers is " + (firstNumber + secondNumber));
    
    }
}
