/*
 * Class: CMSC203 
 * Instructor: Farnaz Eivazi
 * Description: A simple ESP game where the user guesses colors from a file, and the program tracks 
 *              score and writes results to a file.
 * Due: 9/15/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment 
* independently. I have not copied the code from a student or   * any source. I have not given my code to any student.
 * Print your Name here: Samriddhi Agrawal
*/
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class ESPGame {

    public static void main(String[] args) throws IOException{
        final String FILE_PROMPT = "Enter the filename: ";
        final String MENU =
            "\nWould you please choose one of the 4 options from the menu:\n\n" +
            "1-  read and display on the screen first 16 names of colors from a file colors.txt,\n    so the player can select one of them names of colors.\n" +
            "2-  read and display on the screen first 10 names of colors from a file colors.txt,\n    so the player can select one of them names of colors.\n" +
            "3-  read and display on the screen first 5 names of colors from a file colors.txt,\n    so the player can select one of them names of colors.\n" +
            "4-  Exit from a program\n" +
            "Enter the option: ";
        final String RESULTS_FILENAME = "EspGameResults.txt";
        final int FULL_COLOR_COUNT = 16; 
        final int ROUNDS = 3;

        Scanner userInput  = new Scanner(System.in);
        Random rand = new Random();
        boolean exitProgram = false;
        String cont;
        
        //final user info (user chooses option 4 to exit)
        String finalUserName, finalDescription, finalDueDate;
        // Write final output file
        PrintWriter outFile = null;
        
        // Game rounds:
        int correctGuesses = 0;
        int displayCount;
        int menuChoice;
        String userGuess, randColor="";
        int randIndex;
        
        //tracking in file
        
        int lineNum;
        String filename; //inputed by user (colors.txt)
        File file;

        //welcome message
        System.out.println("CMSC203 Assignment1: Test your ESP skills!\nWelcome to ESP - extrasensory perception!");

        do{
        	correctGuesses = 0; 
            do {
            	System.out.print(MENU);
                menuChoice = userInput.nextInt();
                userInput.nextLine(); 
            	if (menuChoice!=1&&menuChoice!=2&&menuChoice!=3&&menuChoice!=4) {
                    System.out.println("Invalid input. Please enter 1, 2, 3, or 4.");
                }
            }while(menuChoice!=1&&menuChoice!=2&&menuChoice!=3&&menuChoice!=4);
            
            if(menuChoice!=4) {
	            if (menuChoice == 1) {
	            	displayCount = FULL_COLOR_COUNT;
	            }
	            else if (menuChoice == 2) {
	            	displayCount = 10;
	            }
	            else{
	            	displayCount = 5;
	            }
	
	            // Ask filename and open file
	            System.out.print("\n" + FILE_PROMPT);
	            filename = userInput.nextLine();
	            file = new File(filename);
	            Scanner fileScanner = new Scanner(file);
	            lineNum = 0;
	            
	            // Display first X (displayCount) colors
	            while (fileScanner.hasNextLine() && lineNum < displayCount) {
	            	lineNum++;
	                System.out.println(lineNum + " " + fileScanner.nextLine());
	            }
	            fileScanner.close();
	            
	            for (int r = 1; r <= ROUNDS; r++) {
	                System.out.println("\nRound " + r + "\n");
	                System.out.println("I am thinking of a color.");
	                System.out.println("Is it one of list of colors above?");
	                System.out.print("Enter your guess: ");
	
	                //Input validation
	               do { 
	                    userGuess = userInput.nextLine();
	                    if(userGuess.length() == 0) {
	                    	System.out.print("Empty guess. Please enter a color name: ");
	                    }
	                } while (userGuess.length() == 0);
	
	                //for comparison (case-insensitive)
	                userGuess = userGuess.toLowerCase();
	
	                // Generate random number 1.. and find the color name at that position in the file
	                randIndex = rand.nextInt(displayCount) + 1; // 1..16
	                Scanner randScanner = new Scanner(file);
	                lineNum = 0;
	
	                // Loop through file line by line until reach randIndex
	                while (randScanner.hasNextLine()) {
	                	String color;
	                	lineNum++;
	                    color = randScanner.nextLine();
	                    if (lineNum == randIndex) {
	                        randColor = color;
	                    }
	                }
	                randScanner.close();
	
	
	                //Compare case-insensitively.
	                if(userGuess.toLowerCase().compareTo(randColor.toLowerCase()) == 0) {
	                    System.out.println("\nI was thinking of " + randColor + ".");
	                    System.out.println("Correct!");
	                    correctGuesses++;
	                } else {
	                    System.out.println("\nI was thinking of " + randColor + ".");
	                }
	            } // end rounds
	
	            System.out.println("\nGame Over\n");
	            System.out.println("You guessed " + correctGuesses + " out of " + ROUNDS + " colors correctly.");
	
	            // Ask to continue
	            System.out.print("\nWould you like to continue a Game? Type Yes/No\n");
	            cont = userInput.nextLine();
	            if (cont.length() > 0 && (cont.equalsIgnoreCase("No") || cont.equalsIgnoreCase("N") )) {
	            	// Exit info
	                System.out.print("\nEnter your name: ");
	                finalUserName = userInput .nextLine();
	                System.out.print("Describe yourself: ");
	                finalDescription = userInput .nextLine();
	                System.out.print("Due Date (MM/DD/YY): ");
	                finalDueDate = userInput .nextLine();
	
	                // Print summary
	                System.out.println();
	                System.out.println("Username: " + finalUserName);
	                System.out.println("User Description: " + finalDescription);
	                System.out.println("Due Date: " + finalDueDate);
	
	                // Write results to the file ESPGameResults.txt
	                outFile = new PrintWriter(new FileWriter(RESULTS_FILENAME));
	
	                outFile.println("Game Over");
	                outFile.println("You guessed " + correctGuesses + " out of "+ROUNDS+" colors correctly.");
	                outFile.println("Due Date: " + finalDueDate);
	                outFile.println("Username: " +finalUserName);
	                outFile.println("User Description: " + finalDescription);
	                outFile.println("Date: "+finalDueDate);
	
	                outFile.close();
	                exitProgram=true;
	            }
            }else {
                // Exit info
                System.out.print("\nEnter your name: ");
                finalUserName = userInput .nextLine();
                System.out.print("Describe yourself: ");
                finalDescription = userInput .nextLine();
                System.out.print("Due Date (MM/DD/YY): ");
                finalDueDate = userInput .nextLine();

                // Print summary
                System.out.println();
                System.out.println("Username: " + finalUserName);
                System.out.println("User Description: " + finalDescription);
                System.out.println("Due Date: " + finalDueDate);

                // Write results to the file EspGameResults.txt
                outFile = new PrintWriter(new FileWriter("EspGameResults.txt"));

                outFile.println("Game Over");
                outFile.println("You guessed " + correctGuesses + " out of "+ROUNDS+" colors correctly.");
                outFile.println("Due Date: " + finalDueDate);
                outFile.println("Username: " +finalUserName);
                outFile.println("User Description: " + finalDescription);
                outFile.println("Date: "+finalDueDate);

                outFile.close();
                exitProgram=true;
                }
            

        } while (exitProgram==false); // end if menu choice 4 chosen

        userInput .close();
    }
    
    

}
