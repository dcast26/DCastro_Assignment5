/*
 * Class: CMSC203
 * Instructor:
 * Description: Static utility class providing statistical computations
 *              on a ragged 2D double array representing store sales data.
 *              Methods compute totals, averages, and min/max values
 *              across the entire array, individual rows, and columns.
 * Due: 
 * Platform/compiler: Eclipse / Java 21
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: __________
 */

/**
 * Provides static utility methods for computing statistics on a ragged
 * 2D double array of store sales data. All methods use nested loops and
 * handle rows of varying lengths (ragged arrays) safely.
 */
public class SalesDataUtility {

    /**
     * Returns the sum of all values in the 2D ragged array.
     *
     * @param data the ragged 2D array of sales values
     * @return the total of all sales values
     */
    public static double getTotal(double[][] data) {
        double total = 0.0;
        for (int r = 0; r < data.length; r++) {
            for (int c = 0; c < data[r].length; c++) {
                total += data[r][c];
            }
        }
        return total;
    }

    /**
     * Returns the average of all values in the 2D ragged array.
     * Counts the total number of elements across all rows.
     *
     * @param data the ragged 2D array of sales values
     * @return the average sales value, or 0.0 if the array is empty
     */
    public static double getAverage(double[][] data) {
        int count = 0;
        for (int r = 0; r < data.length; r++) {
            count += data[r].length;
        }
        if (count == 0) return 0.0;
        return getTotal(data) / count;
    }

    /**
     * Returns the total of all values in the specified row.
     *
     * @param data the ragged 2D array of sales values
     * @param row  the row index to sum
     * @return the sum of sales values in the given row
     */
    public static double getRowTotal(double[][] data, int row) {
        double total = 0.0;
        for (int c = 0; c < data[row].length; c++) {
            total += data[row][c];
        }
        return total;
    }

    /**
     * Returns the total of all values in the specified column.
     * Rows that do not have that column index are skipped safely.
     *
     * @param data the ragged 2D array of sales values
     * @param col  the column index to sum
     * @return the sum of sales values in the given column
     */
    public static double getColumnTotal(double[][] data, int col) {
        double total = 0.0;
        for (int r = 0; r < data.length; r++) {
            if (col < data[r].length) {
                total += data[r][col];
            }
        }
        return total;
    }

    /**
     * Returns the highest value in the specified row.
     *
     * @param data the ragged 2D array of sales values
     * @param row  the row index to search
     * @return the highest sales value in the given row
     */
    public static double getHighestInRow(double[][] data, int row) {
        double highest = data[row][0];
        for (int c = 1; c < data[row].length; c++) {
            if (data[row][c] > highest) {
                highest = data[row][c];
            }
        }
        return highest;
    }

    /**
     * Returns the lowest value in the specified row.
     *
     * @param data the ragged 2D array of sales values
     * @param row  the row index to search
     * @return the lowest sales value in the given row
     */
    public static double getLowestInRow(double[][] data, int row) {
        double lowest = data[row][0];
        for (int c = 1; c < data[row].length; c++) {
            if (data[row][c] < lowest) {
                lowest = data[row][c];
            }
        }
        return lowest;
    }

    /**
     * Returns the highest value across the entire 2D ragged array.
     *
     * @param data the ragged 2D array of sales values
     * @return the highest sales value found in the array
     */
    public static double getHighestInArray(double[][] data) {
        double highest = data[0][0];
        for (int r = 0; r < data.length; r++) {
            for (int c = 0; c < data[r].length; c++) {
                if (data[r][c] > highest) {
                    highest = data[r][c];
                }
            }
        }
        return highest;
    }

    /**
     * Returns the lowest value across the entire 2D ragged array.
     *
     * @param data the ragged 2D array of sales values
     * @return the lowest sales value found in the array
     */
    public static double getLowestInArray(double[][] data) {
        double lowest = data[0][0];
        for (int r = 0; r < data.length; r++) {
            for (int c = 0; c < data[r].length; c++) {
                if (data[r][c] < lowest) {
                    lowest = data[r][c];
                }
            }
        }
        return lowest;
    }
}
