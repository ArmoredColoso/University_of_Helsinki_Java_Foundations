
import java.util.Scanner;

public class SecondsInADay {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Write your program here
        
        // Ask the user for the number of days
        System.out.println("How many days would you like to convert to seconds?");
        
        // Read the String user input, convert it into integer and store it in an int variable called numberOfDays
        int numberOfDays = Integer.valueOf(scanner.nextLine());
        
        // Calculation of days into seconds and store the answer in an integer variable called numberOfSeconds
        int numberOfSeconds = numberOfDays * 24 * 60 * 60;
        
        // Print the numberOfSeconds
        System.out.println(numberOfSeconds);
        
    }
}
