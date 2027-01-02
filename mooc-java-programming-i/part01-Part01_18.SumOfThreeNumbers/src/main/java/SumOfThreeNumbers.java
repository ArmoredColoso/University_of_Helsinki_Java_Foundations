
import java.util.Scanner;

public class SumOfThreeNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Write your program here
        
        // Prompt the user to enter the 1st number
        System.out.println("Give the first number:");
        
        // Read the String input from the user, convert it into integer then store it into an int variable called firstNumber
        int firstNumber = Integer.valueOf(scanner.nextLine());
        
        // Prompt the user to enter the 2nd number
        System.out.println("Give the second number:");
        
        // Read the String input from the user, convert it into integer then store it into an int variable called secondNumber
        int secondNumber = Integer.valueOf(scanner.nextLine());
        
        
        // Prompt the user to enter the 3rd number
        System.out.println("Give the third number:");
        
        // Read the String input from the user, convert it into integer then store it into an int variable called thirdNumber
        int thirdNumber = Integer.valueOf(scanner.nextLine());
        
        // Print the sum of numbers
        System.out.println("The sum of the numbers is " + (firstNumber + secondNumber + thirdNumber));
        
    }
}
