
import java.util.Scanner;

public class IntegerInput {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // write your program here
        
        // Prompt the user to insert a value
        System.out.println("Give a number:");
        
        /* Recieve the value input from the user as String, convert it into integer, then store it in int variable called value,
        which will be saved in the program memory */
        int value = Integer.valueOf(scanner.nextLine());
        
        // Print the value provided by the user
        System.out.println("You gave the number " + value);
    }
}
