
import java.util.Scanner;

public class MessageThreeTimes {

    public static void main(String[] args) {
        // Creates a Scanner object to read user input from the keyboard
        Scanner scanner = new Scanner(System.in);

        System.out.println("Write a message:");
        // Write your program here
        
        // Receive the user String input and store it in a String variable in the memory of the program
        String input = scanner.nextLine();
        
        // Print the output first time
        System.out.println(input);
        
        // Print the output second time
        System.out.println(input);
        
        // Print the output third time
        System.out.println(input);
        
    }
}
