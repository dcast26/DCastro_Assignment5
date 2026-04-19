/*
 * Class: CMSC203
 * Instructor:
 * Description: File I/O helper class for the Store Sales Data Processor.
 *              Provides static methods to read a ragged 2D sales array from
 *              a text file and to write a formatted summary report to a file.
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
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;

/**
 * Handles reading sales data from a text file into a ragged 2D array
 * and writing a computed summary report back to a file.
 * Each line of the input file represents one department's daily sales,
 * with values separated by spaces.
 */
public class SalesFileIO {

    /**
     * Reads sales data from the specified text file into a ragged 2D array.
     * Each line becomes one row; tokens on that line become the column values.
     * Blank lines are ignored.
     *
     * @param filename the path to the input data file
     * @return a ragged double[][] where each row holds one department's sales
     * @throws FileNotFoundException if the specified file cannot be found
     * @throws NumberFormatException if a token cannot be parsed as a double
     */
    public static double[][] readSalesData(String filename)
            throws FileNotFoundException, NumberFormatException {

        ArrayList<double[]> rows = new ArrayList<>();

        Scanner fileScan = new Scanner(new File(filename));
        while (fileScan.hasNextLine()) {
            String line = fileScan.nextLine().trim();
            if (line.isEmpty()) continue;

            String[] tokens = line.split("\\s+");
            double[] row = new double[tokens.length];
            for (int i = 0; i < tokens.length; i++) {
                row[i] = Double.parseDouble(tokens[i]);
            }
            rows.add(row);
        }
        fileScan.close();

        // Convert ArrayList to double[][]
        double[][] data = new double[rows.size()][];
        for (int r = 0; r < rows.size(); r++) {
            data[r] = rows.get(r);
        }
        return data;
    }

    /**
     * Writes a formatted summary report to the specified output file.
     * The report includes the overall total, average, highest and lowest
     * values, per-row totals, and per-column totals.
     *
     * @param filename the path of the output summary file to create/overwrite
     * @param data     the ragged 2D array of sales data to summarize
     * @throws IOException if the file cannot be written
     */
    public static void writeSummary(String filename, double[][] data)
            throws IOException {

        PrintWriter pw = new PrintWriter(filename);

        pw.printf("Total sales: %.2f%n", SalesDataUtility.getTotal(data));
        pw.printf("Average sale: %.2f%n", SalesDataUtility.getAverage(data));

        // Per-row totals
        for (int r = 0; r < data.length; r++) {
            pw.printf("Row %d total: %.2f%n", r, SalesDataUtility.getRowTotal(data, r));
        }

        // Determine the maximum number of columns across all rows
        int maxCols = 0;
        for (int r = 0; r < data.length; r++) {
            if (data[r].length > maxCols) {
                maxCols = data[r].length;
            }
        }

        // Per-column totals (skips rows that don't have this column)
        for (int c = 0; c < maxCols; c++) {
            pw.printf("Column %d total: %.2f%n", c, SalesDataUtility.getColumnTotal(data, c));
        }

        pw.close();
    }
}
