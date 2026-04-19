/*
 * Class: CMSC203
 * Instructor:
 * Description: Console-based driver for the Store Sales Data Processor.
 *              Prompts the user for input and output file names, reads
 *              the sales data, computes and displays statistics, and
 *              writes a summary report to the output file.
 * Due:
 * Platform/compiler: Eclipse / Java 21
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: __________
 */

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

/**
 * Console driver for the Store Sales Data Processor.
 * Coordinates user input, file I/O, and statistical output
 * using SalesFileIO and SalesDataUtility.
 */
public class SalesAppDriver {

    /**
     * Entry point for the console application. Prompts the user for an
     * input file and an output file, reads the sales data, displays
     * computed statistics to the console, and writes a summary file.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter input file name: ");
        String inputFile = keyboard.nextLine().trim();

        System.out.print("Enter output file name: ");
        String outputFile = keyboard.nextLine().trim();

        keyboard.close();

        double[][] data;

        // Read sales data from file
        try {
            data = SalesFileIO.readSalesData(inputFile);
        } catch (FileNotFoundException e) {
            System.out.println("ERROR: Input file not found: " + inputFile);
            return;
        } catch (NumberFormatException e) {
            System.out.println("ERROR: Invalid number in data file.");
            return;
        }

        // Compute and display overall statistics
        System.out.printf("%nTotal sales:   %.2f%n", SalesDataUtility.getTotal(data));
        System.out.printf("Average sale:  %.2f%n",  SalesDataUtility.getAverage(data));
        System.out.printf("Highest sale:  %.2f%n",  SalesDataUtility.getHighestInArray(data));
        System.out.printf("Lowest sale:   %.2f%n%n", SalesDataUtility.getLowestInArray(data));

        // Per-row statistics
        for (int r = 0; r < data.length; r++) {
            System.out.printf("Row %d  -> Total: %.2f  Highest: %.2f  Lowest: %.2f%n",
                    r,
                    SalesDataUtility.getRowTotal(data, r),
                    SalesDataUtility.getHighestInRow(data, r),
                    SalesDataUtility.getLowestInRow(data, r));
        }

        // Per-column totals
        int maxCols = 0;
        for (int r = 0; r < data.length; r++) {
            if (data[r].length > maxCols) maxCols = data[r].length;
        }

        System.out.println();
        for (int c = 0; c < maxCols; c++) {
            System.out.printf("Column %d total: %.2f%n",
                    c, SalesDataUtility.getColumnTotal(data, c));
        }

        // Write summary to output file
        try {
            SalesFileIO.writeSummary(outputFile, data);
            System.out.println("\nSummary written to: " + outputFile);
        } catch (IOException e) {
            System.out.println("ERROR writing summary file: " + e.getMessage());
        }
    }
}
