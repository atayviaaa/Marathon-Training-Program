
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {

    // Parallel arrays
    static String[] runnerNames = new String[5];
    static double[][] dailyMiles = new double[5][7];

    // Arrays to store calculated results
    static double[] totalMiles = new double[5];
    static double[] averageMiles = new double[5];

    public static void main(String[] args) {

        // Read data from the input file
        readData();

        // Calculate weekly totals and daily averages
        calculateMiles();

        // Display the results
        displayResults();
    }

    // Method to read runner names and mileage from the file
    public static void readData() {

        try {
            File file = new File("marathonData.txt");
            Scanner inputFile = new Scanner(file);

            for (int i = 0; i < runnerNames.length; i++) {

                runnerNames[i] = inputFile.next();

                for (int j = 0; j < dailyMiles[i].length; j++) {
                    dailyMiles[i][j] = inputFile.nextDouble();
                }
            }

            inputFile.close();

        } catch (FileNotFoundException e) {
            System.out.println("Error: marathonData.txt was not found.");
            System.exit(1);
        }
    }

    // Method to calculate total and average miles
    public static void calculateMiles() {

        for (int i = 0; i < runnerNames.length; i++) {

            double sum = 0;

            for (int j = 0; j < dailyMiles[i].length; j++) {
                sum += dailyMiles[i][j];
            }

            totalMiles[i] = sum;
            averageMiles[i] = sum / 7;
        }
    }

    // Method to display each runner's results
    public static void displayResults() {

        String[] days = {
                "Monday", "Tuesday", "Wednesday",
                "Thursday", "Friday", "Saturday", "Sunday"
        };

        System.out.println("==============================================");
        System.out.println("       MARATHON TRAINING WEEKLY REPORT");
        System.out.println("==============================================");

        for (int i = 0; i < runnerNames.length; i++) {

            System.out.println("\nRunner: " + runnerNames[i]);
            System.out.println("----------------------------------------------");

            for (int j = 0; j < dailyMiles[i].length; j++) {
                System.out.printf("%-12s: %.2f miles%n",
                        days[j], dailyMiles[i][j]);
            }

            System.out.println("----------------------------------------------");

            System.out.printf("Total Weekly Miles: %.2f miles%n",
                    totalMiles[i]);

            System.out.printf("Average Daily Miles: %.2f miles%n",
                    averageMiles[i]);

            System.out.println("==============================================");
        }
    }
}
