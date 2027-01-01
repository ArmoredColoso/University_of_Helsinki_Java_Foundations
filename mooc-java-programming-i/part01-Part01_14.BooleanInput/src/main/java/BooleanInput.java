
import java.util.Scanner;

public class BooleanInput {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // write your program here
        
        // Prompt the user to insert a boolean value
        System.out.println("Write something:");
        
        // Receive a String input from the user, convert it into boolean and store it into a boolean variable called state
        boolean state = Boolean.valueOf(scanner.nextLine());
        
        // Print the output
        System.out.println("True or false? " + state);
    
    }
}
