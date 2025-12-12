/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hospitaloperationsreport;

/**
 *
 * @author RC_Supps
 */
import java.util.Scanner;
import java.text.DecimalFormat;

public class HospitalOperationsApp {

    // Hospital Operations Data for 2 years (rows) and 3 quarters (columns)
    private static final int[][] OPERATIONS_DATA = {
        {320, 175, 380}, // Year 1: Q1, Q2, Q3
        {210, 125, 360}  // Year 2: Q1, Q2, Q3
    };

    private static final Operations OPERATIONS_CALCULATOR = new Operations();
    // Decimal format to display average with 2 decimal places (as shown in sample)
    private static final DecimalFormat DF = new DecimalFormat("0.00");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            displayMenu();
            System.out.print("Please enter the operation results to display: ");
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                processChoice(choice);
            } else {
                System.out.println("Invalid input. Please enter a number (1-5).");
                scanner.next(); // Consume the invalid input
                choice = 0;
            }

        } while (choice != 5);

        System.out.println("Exiting application.");
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n--- Operations Menu ---");
        System.out.println("1) Total Operations");
        System.out.println("2) Average Operations");
        System.out.println("3) Max Operations");
        System.out.println("4) Min Operations");
        System.out.println("5) Exit");
        System.out.println("-----------------------");
    }

    private static void processChoice(int choice) {
        switch (choice) {
            case 1:
                displayTotalOperations();
                break;
            case 2:
                displayAverageOperations();
                break;
            case 3:
                displayMaxOperations();
                break;
            case 4:
                displayMinOperations();
                break;
            case 5:
                // Exit handled in main loop
                break;
            default:
                System.out.println("Invalid choice. Please select a number from 1 to 5.");
        }
    }

    private static void displayTotalOperations() {
        int total = OPERATIONS_CALCULATOR.TotalOperations(OPERATIONS_DATA);
        printReport("Total Operations", String.valueOf(total));
    }

    private static void displayAverageOperations() {
        double average = OPERATIONS_CALCULATOR.AverageOperations(OPERATIONS_DATA);
        // Format to 2 decimal places for output matching the sample
        String formattedAverage = DF.format(average);
        printReport("Average Operations", formattedAverage);
    }

    private static void displayMaxOperations() {
        int max = OPERATIONS_CALCULATOR.MaxOperations(OPERATIONS_DATA);
        printReport("Max Operations", String.valueOf(max));
    }

    private static void displayMinOperations() {
        int min = OPERATIONS_CALCULATOR.MinOperations(OPERATIONS_DATA);
        printReport("Min Operations", String.valueOf(min));
    }

    /**
     * Prints the report in the format specified by the sample screenshots.
     * @param description The label for the result (e.g., "Total Operations").
     * @param value The calculated value to display.
     */
    private static void printReport(String description, String value) {
        String separator = "---------------------";
        System.out.println("\nHOSPITAL OPERATIONS APPLICATION");
        System.out.println(separator);
        System.out.printf("%-20s: %s%n", description, value);
        System.out.println(separator);
    }
}
