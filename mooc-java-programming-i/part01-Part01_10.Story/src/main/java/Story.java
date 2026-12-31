
import java.util.Scanner;

public class Story {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Write your program here
        
        // Printing the introduction of the story
        System.out.println("I will tell you a story, but I need some information first.");
         
        // Prompt the user for the main character's name
        System.out.println("What is the main character called?");
        
        /* Ask the user to input the main character name and store it in a String variable called CharacterName, that will be stored in
        the memory of the program */
        String CharacterName = scanner.nextLine();
        
        // Prompt the user for the main character's job
        System.out.println("What is their job?");
        
        /* Ask the user to input the main character job and store it in a String variable called CharacterJob, that will be stored in
        the memory of the program */
        String CharacterJob = scanner.nextLine();
        
        // Continue the story
        System.out.println("Here is the story:");
        System.out.println("Once upon a time there was " + CharacterName + ", who was " + CharacterJob + ".");
        System.out.println("On the way to work, " + CharacterName + " reflected on life.");
        System.out.println("Perhaps " + CharacterName + " will not be " + CharacterJob + " forever.");
        
       }
    }
