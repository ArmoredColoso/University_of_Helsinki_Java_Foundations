
import java.util.Scanner;

public class DoubleInput {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // write your program here
        
        // Prompts the user to insert a floating-point number
        System.out.println("Give a number:");

        // Convert the String user input to a floating-point number, then store it in a double type variable
        double number = Double.valueOf(scanner.nextLine());

        // Print the double variable variable along with a text
        System.out.println("You gave the number " + number);
    }
}
