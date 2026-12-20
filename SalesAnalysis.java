import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/**
 * Analyzes weekly sales data.
 *
 * @author Noelle Dang
 * @version v1.0
 * @since 12/16/2026
 */
public class SalesAnalysis {
    public static final int WEEKS_IN_MONTH = 4;

    private double[] weeklyTotal;
    private int lineNumber = 0;
    private String inputFile;

    /**
     * Initializes the file and array.
     *
     * @param inputFile the input file name
     */
    public SalesAnalysis(String inputFile) {
        this.inputFile = inputFile;
        weeklyTotal = new double[WEEKS_IN_MONTH];
    }

    /**
     * Reads and splits each line of the file.
     *
     * @throws IOException if the file cannot be opened
     */
    public void processFile() throws IOException {
        File file = new File(inputFile);
        Scanner input = new Scanner(file);

        while (input.hasNextLine()) {
            String line = input.nextLine();
            String[] inArray = line.split(",");
            setArrayElement(inArray);
        }

        input.close();
    }

    /**
     * Totals the sales for one week.
     *
     * @param inArray the daily sales
     */
    private void setArrayElement(String[] inArray) {
        double total = 0;

        for (String sale : inArray) {
            total += Double.parseDouble(sale);
        }

        weeklyTotal[lineNumber] = total;
        lineNumber++;
    }

    /**
     * Prints the weekly sales and overall totals.
     */
    public void writeOutput() {
        double min = weeklyTotal[0];
        double max = weeklyTotal[0];
        double totalSales = 0;
        double dailySales;
        int minWeek = 0;
        int maxWeek = 0;

        for (int i = 0; i < weeklyTotal.length; i++) {
            totalSales += weeklyTotal[i];
            dailySales = weeklyTotal[i] / 7;

            if (weeklyTotal[i] < min) {
                min = weeklyTotal[i];
                minWeek = i;
            }

            if (weeklyTotal[i] > max) {
                max = weeklyTotal[i];
                maxWeek = i;
            }

            System.out.println("Week" + (i + 1) + " Info");
            System.out.printf("Total Sales: $%,.2f%n", weeklyTotal[i]);
            System.out.printf("Avg Daily Sales for Week: $%,.2f%n%n", dailySales);
        }

        System.out.printf("Total Sales for all Weeks: $%,.2f%n", totalSales);
        System.out.printf("Avg Weekly Sales: $%,.2f%n", totalSales / WEEKS_IN_MONTH);
        System.out.println("Week" + (maxWeek + 1) + " had the highest amount of sales");
        System.out.println("Week" + (minWeek + 1) + " had the lowest amount of sales");
    }
}
