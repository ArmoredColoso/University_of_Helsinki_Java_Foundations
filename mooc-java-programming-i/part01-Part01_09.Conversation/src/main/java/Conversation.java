
import java.util.Scanner;

public class Conversation {

    public static void main(String[] args) {
        // Creates a Scanner object to read user input from the keyboard
        Scanner scanner = new Scanner(System.in);

        // Write your program here
        
        // The first message to prompt the user for the first input
        System.out.println("Greetings! How are you doing?");
        
        // Taking the input of the user and store it in a String variable called Answer1, which will be stored in the program memory
        String Answer1 = scanner.nextLine();
        
        // The second message to prompt the user for the second input
        System.out.println("Oh, how interesting. Tell me more!");
        
        // Taking the input of the user and store it in a String variable called Answer2, which will be stored in the program memory
        String Answer2 = scanner.nextLine();
        
        // The third message be printed
        System.out.println("Thanks for sharing!");
        
    }
}
