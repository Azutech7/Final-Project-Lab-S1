import java.util.*;
import java.io.*;

/**
 * A utility class for processing registration info
 * 
 * @author Mason Heuberger, mheuberger@student.sdccd.edu
 * @version 1.0
 * @since 2026-12-12
 */
public class RegistrationMethods {
    private String inputFileName, outputFileName;

    public final static int REG_MONTH = 4;
    public final static int REG_YEAR = 2025;

    /**
     * Asks the user for an input file name,
     * verifies its existence, and then asks
     * for the output file path
     */
    public void setFileNames() {
        Scanner kbIn = new Scanner(System.in);

        do {
            System.out.print("Enter the path to the registrations.csv file (ie /tmp/registration.csv): ");
            inputFileName = kbIn.nextLine();
        } while (!new File(inputFileName).isFile());
            
        System.out.print("Enter the path where output.txt should be saved (ie /tmp/output.txt): ");
        outputFileName = kbIn.nextLine();
    }

    /**
     * Scans the data input file to find
     * how many elements the array will need
     * 
     * @return the necessary number of elements
     * @throws IOException if an I/O error occurs while accessing the file
     */
    public int getArraySize() throws IOException {
        File inputFile = new File(inputFileName);
        Scanner inputFileScanner = new Scanner(inputFile);

        int count = 0;

        while (inputFileScanner.hasNext()) {
            count++;
            inputFileScanner.nextLine();
        }

        inputFileScanner.close();
        return count-1;
    }

    /**
     * Processes the input data file and stores
     * the information in the given array
     * 
     * @param inArray array to store retrieved information
     * @throws IOException if an I/O error occurs while accessing the file
     */
    public void processTextToArray(CarOwner[] inArray) throws IOException {
        File inputFile = new File(inputFileName);
        Scanner inputFileScanner = new Scanner(inputFile);

        if (inputFileScanner.hasNext()) // In case of empty file
            inputFileScanner.nextLine(); // For header

        int index = 0;

        while (inputFileScanner.hasNext()) {
            String line = inputFileScanner.nextLine();
            String[] tokens = line.split(",");
            
            CarOwner tempCarOwner = new CarOwner(tokens[1], tokens[0], tokens[2], Integer.parseInt(tokens[3]), Integer.parseInt(tokens[4]));
            
            inArray[index] = tempCarOwner;
            index++;
        }

        inputFileScanner.close();
    }

    /**
     * Stores the given data into the output file
     * and precedes it with a header
     * 
     * @param inMsg the data's header
     * @param inArray the data to store
     * @throws IOException if an I/O error occurs while accessing the file
     */
    public void printArrayToFile(String inMsg, CarOwner[] inArray) throws IOException {
        try (PrintWriter output = new PrintWriter(new FileWriter(outputFileName, true))) {
            output.println(inMsg);
            
            for (CarOwner owner : inArray)
                output.println(owner);

            output.println();
        }
    }

    /**
     * Checks the given array for and stores a
     * separate array of overdue CarOwners
     * 
     * @param inArray the array to check
     * @return array of overdue CarOwners
     */
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray) {
        int count = 0;

        for (CarOwner owner : inArray) {
            if (monthDifference(owner) < -12)
                count++;
        }

        CarOwner[] expired = new CarOwner[count];

        int index = 0;

        for (CarOwner owner : inArray) {
            if (monthDifference(owner) < -12) {
                expired[index] = owner;
                index++;
            }
        }

        return expired;
    }

    /**
     * Checks the given array for and stores a
     * separate array of almost due CarOwners
     * 
     * @param inArray the array to check
     * @return array of almost due CarOwners
     */
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray) {
        int count = 0;

        for (CarOwner owner : inArray) {
            if (monthDifference(owner) <= -10 && monthDifference(owner) >= -12)
                count++;
        }

        CarOwner[] almostExpired = new CarOwner[count];

        int index = 0;

        for (CarOwner owner : inArray) {
            if (monthDifference(owner) <= -10 && monthDifference(owner) >= -12) {
                almostExpired[index] = owner;
                index++;
            }
        }

        return almostExpired;
    }

    /**
     * Helper method to calculate the amount
     * of months that have passed for a given CarOwner
     * 
     * A number that is past the current registration
     * window is returned as a negative, but is not
     * necessarily overdue
     * 
     * @param owner CarOwner to check the registration date of
     * @return the amount of months that have passed
     */
    private int monthDifference(CarOwner owner) {
        return (owner.getYear() * 12 + owner.getMonth()) - (REG_YEAR * 12 + REG_MONTH);
    }

    /**
     * Gets the output file's name
     * 
     * @return the output file name
     */
    public String getOutputFileName() {
        return outputFileName;
    }

}