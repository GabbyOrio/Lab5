import java.util.Scanner;
import java.io.*;  //Note - Since we are using multiple classes from java.io, we can use the * wildcard vs listing each individually.  Any 2+, it is best to use *

/**
 * This program processes a file containing lines of student scores
 * 1) Prompts the user for an input file name and output file name
 * 2) Reads lines of scores from the input file
 * 3) For each line, computes number of As, Bs, Cs, Ds, Fs, min, max, and average
 * 4) Writes the results to an output file
 * 
 * @author Gabby Orio, gorio@student.sdccd.edu
 * @version v1.0
 * @since 10/04/25
 */
public class Grades {
    public static void main (String[] args) throws IOException{  //look how small main() is when we divide and conquer into (resusable) methods!  Only 4 lines!!!
        String inFile, outFile;
        inFile = getInFile();
        outFile = getOutFile();
        
        processFile(inFile, outFile);
    }

    /**
     * Uses Scanner to get and return input file name
     * @return Name of file from Scanner
     */
    public static String getInFile() throws IOException{
        String fileName;
        File file;
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the name of the input file (ie input.txt): ");  
        fileName = keyboard.nextLine();
        file = new File(fileName);
        //while loop pit to ensure that file exists 
        while (!file.exists()) {
            System.out.print("File not found. Please re-enter the name of the input file (ie input.txt): ");  
            fileName = keyboard.nextLine();
            file = new File(fileName);
        }
        return fileName;
    }
    /**
     * Uses scanner to get and return output file name
     * @return Name of file to write output to
     */
    public static String getOutFile() {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the name of the output file (ie output.txt): "); 
        return keyboard.nextLine();
    }
    /**
     * Processes an input file of student grades line by line, 
     * computes grade distributions (A-F), high, low, and average.
     * It then writes results to an output file
     * 
     * @param in Name of the input file
     * @param out Name of the output file
     */
    public static void processFile(String in, String out) throws IOException {
        int number, As, Bs, Cs, Ds, Fs, min, max, total, counter;
        int set = 1;
        double avg;
        File inputFile = new File(in);
        Scanner inStream = new Scanner(inputFile);
        PrintWriter outStream = new PrintWriter(out);

        //outer while loop to test if Scanner object .hasNextLine()
        while (inStream.hasNextLine()) {
            //set As=Bs=Cs=Ds=Fs=count=0 since new line of scores to average
            As = Bs = Cs = Ds = Fs = counter = 0;
            avg = 0.0;
            Scanner lineScan = new Scanner(inStream.nextLine());
            
            number = lineScan.nextInt(); //first number on the line
            min = max = number;
            total = counter = 0;
            while(number != -1) {
                if (number < min) {
                    min = number;
                }
                if (number > max) {
                    max = number;
                }
                counter++;
                total += number;
                //increments the proper letter grade accumulators
                if (number >= 90) {
                    As++;
                } else if (number >= 80) {
                    Bs++;
                } else if (number >= 70) {
                    Cs++;
                } else if (number >= 60) {
                    Ds++;
                } else {
                    Fs++;
                }
                number = lineScan.nextInt();
            }
            outStream.println("Set " + set + " of grades calculated");
            set++;
            //determines whether a line with -1 only, if so, count is still 0
            if (counter == 0) {
                outStream.println("No grades to average\n");
            } else {
                outStream.println("Number of As: " + As);
                outStream.println("Number of Bs: " + Bs);
                outStream.println("Number of Cs: " + Cs);
                outStream.println("Number of Ds: " + Ds);
                outStream.println("Number of Fs: " + Fs);
                outStream.println("The high score was: " + max);
                outStream.println("The low score was: " + min);
                avg = (double) total / counter; // compute avg
                outStream.printf("The avg score is: %.1f%n%n", avg);
            }
        }
        System.out.println("Grade processing is completed");
        System.out.println("You can retrieve the output file at " + out);
        inStream.close();
        outStream.close();
    }
}