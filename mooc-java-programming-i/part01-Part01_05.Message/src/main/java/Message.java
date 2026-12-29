
import java.util.Scanner;

public class Message {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Write a message:");
        // Write your program here
        
        /* Read the String that was input by the user and assign it to the program memory through a String variable
        String message = ("string that was given as input") */
        String message = scanner.nextLine();
        
        // Print the user input String
        System.out.println(message);
    }
}
