
import java.util.Scanner;

public class Greeting {

    public static void main(String[] args) {
        // Creates a Scanner object to read user input from the keyboard
        Scanner scanner = new Scanner(System.in);

        // Write your program here
        
        // A text that prompts the user for their name
        System.out.println("What's your name?");
        
        // Receive the input from the user, store it in a String variable that is saved in the program memory
        String name = scanner.nextLine();
        
        // Print out the greeting message
        System.out.println("Hi " + name);
    }
}
    