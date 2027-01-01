
import java.util.Scanner;

public class DifferentTypesOfInput {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // Write your program here
        
        // Prompt the user to input a string
        System.out.println("Give a string:");
        
        // Receive a String input from the user, and store it in a String variable called text
        String text = scan.nextLine();
        
        // Prompt the user to input an integer
        System.out.println("Give an integer:");
        
        // Receive a String input from the user, convert it into integer and store it in an int variable called value
        int value = Integer.valueOf(scan.nextLine());
        
        // Prompt the user to input an floating-point number
        System.out.println("Give a double:");
        
        // Receive a String input from the user, convert it into double and store it in an double variable called decimalNumber
        double decimalNumber = Double.valueOf(scan.nextLine());
        
        // Prompt the user to input a Boolean state
        System.out.println("Give a boolean:");
        
        // Receive a String input from the user, convert it into boolean and store it in a boolean variable called state
        boolean state = Boolean.valueOf(scan.nextLine());
        
        // Print the output of all inputs
        System.out.println("You gave the string " + text);
        System.out.println("You gave the integer " + value);
        System.out.println("You gave the double " + decimalNumber);
        System.out.println("You gave the boolean " + state);
        
        
    }
}
