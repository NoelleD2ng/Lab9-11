import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/**
 * Runs the sales analysis.
 *
 * @author Noelle Dang
 * @version v1.0
 * @since 12/16/2026
 */
public class SalesAnalysisDemo {
    /**
     * Prompts the user for a file.
     *
     * @param args command-line arguments
     * @throws IOException if the file cannot be opened
     */
    public static void main(String[] args) throws IOException {
        Scanner keyboard = new Scanner(System.in);
        String fileName;
        File file;

        do {
            System.out.print("Enter the path to the SalesData.txt file: ");
            fileName = keyboard.nextLine();
            file = new File(fileName);

            if (!file.isFile()) {
                System.out.println("File not found. Please try again.");
            }
        } while (!file.isFile());

        System.out.println();
        SalesAnalysis analysis = new SalesAnalysis(fileName);
        analysis.processFile();
        analysis.writeOutput();

        keyboard.close();
    }
}
