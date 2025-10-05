import java.util.Scanner;

/**
 * A  program that checks whether a given whole number (> 2) is prime
 * 1) Prompts user to enter a number > 2.
 * 2) Checks if the number is prime using a helper method.
 * 3) Repeats the process if the user chooses to continue
 * 
 * @author Gabby Orio, gorio@student.sdccd.edu
 * @version v1.0
 * @since 10/04/25
 */
public class Prime {
    public static void main (String[] args) {
        boolean isPrime;
        int number;
        String playAgain;
        
        Scanner keyboard = new Scanner(System.in);
        
        do {
            System.out.print("Enter a whole number>2 (ie 19) to test if prime: ");
            number = keyboard.nextInt();

            // handles invalid inputs
            while (number <= 2) {
                System.out.print("Please enter a number greater than 2: ");
                number = keyboard.nextInt();
            }

            // checks if input is prime using helper method
            if (testForPrime(number)) {
                System.out.println(number + " is prime");
            } else {
                System.out.println(number + " is not prime");
            }

            // ask if user wants to check another number
            System.out.print("Enter yes to test another number, no to exit: ");
            keyboard.nextLine();
            playAgain = keyboard.nextLine().trim().toLowerCase();

        } while (playAgain.equals("yes")); // continue only if user types "yes"

        System.out.println("Program exited.");
    }

    /**
     * Determines whether the inputted number is prime
     *
     * @param number the integer to test (must be greater than 2)
     * @return true if the number is prime, false if it isn't
     */
    public static boolean testForPrime(int number) {
        int inNumberSqRt  = (int)Math.sqrt(number);
        boolean isPrimeMeth = true;
 
        for(int i = 2; isPrimeMeth && i <= inNumberSqRt; i++){ 
           if (number % i == 0) {
                isPrimeMeth = false; // not prime
            }
        }
        return isPrimeMeth;
    }
}