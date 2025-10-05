import java.util.Scanner;

/**
 * Calculates and displays the distance an object falls over a given number of seconds
 * 1) Prompts for number of seconds.
 * 2) Calculates distance fallen each second using formula
 * 3) Displays a table of time and distance
 *                    
 * @author Gabby Orio, gorio@student.sdccd.edu
 * @version v1.0
 * @since 10/04/25
 */
public class FallingDistance { 
    //public constant for acceleration
    public static final double ACCELERATION = 9.8;  
    public static void main (String[] args) {
        Scanner keyboard = new Scanner(System.in);
        double distance;
        int numOfSecs;

        System.out.print("Please enter how many seconds to compute: ");
        numOfSecs = keyboard.nextInt();
        
        // prints the results header in a formatted manner
        System.out.println("\nTime(secs)\tDistance(m)");
        System.out.println("=========\t===========");
        
        // obtains and prints the distance for each second
        for (int i = 1; i <= numOfSecs; ++i) {
            distance = getDistance(i);
            System.out.printf("%d\t\t%.1f%n", i, distance);
        }
    }
    /**
     * The getDistance method computes distance traveled after an inputted number of seconds using a formula
     * 
     * @param numOfSecs The number of seconds
     * @return The distance traveled after a given amount of seconds
     */
    public static double getDistance(int numOfSecs) {
        return 0.5 * ACCELERATION * Math.pow(numOfSecs,2);
    }
}