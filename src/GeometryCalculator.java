import java.util.Scanner;

public class GeometryCalculator {
    // Scanner object for user input (static so it can be used in all methods)
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Simple Geometry Calculator ===");

        // Get validated user input
        double length = getValidatedInput("Enter the length of the rectangle: ");
        double width = getValidatedInput("Enter the width of the rectangle: ");

        // Perform calculations
        double area = calculateRectangle(length, width, "area");
        double perimeter = calculateRectangle(length, width, "perimeter");

        // Display results
        displayResults(length, width, area, perimeter);

        scanner.close();
    }

    /**
     * Task 1: Get validated user input (no negative numbers allowed)
     * @param prompt The message to display to the user
     * @return A valid non-negative number
     */
    public static double getValidatedInput(String prompt) {
        double value;

        while (true) {
            System.out.print(prompt);

            // Check if input is a valid number
            if (scanner.hasNextDouble()) {
                value = scanner.nextDouble();

                // Check if value is non-negative
                if (value >= 0) {
                    return value;
                } else {
                    System.out.println("Error: Negative values are not allowed. Please enter a non-negative number.");
                }
            } else {
                System.out.println("Error: Invalid input. Please enter a valid number.");
                scanner.next(); // Clear the invalid input
            }
        }
    }

    /**
     * Task 2: Core calculation method
     * Calculates either area or perimeter based on the calculationType parameter
     * @param length The length of the rectangle
     * @param width The width of the rectangle
     * @param calculationType "area" or "perimeter"
     * @return The calculated area or perimeter
     */
    public static double calculateRectangle(double length, double width, String calculationType) {
        if (calculationType.equalsIgnoreCase("area")) {
            // AREA = LENGTH * WIDTH
            return length * width;
        } else if (calculationType.equalsIgnoreCase("perimeter")) {
            // PERIMETER = 2 * (LENGTH + WIDTH)
            return 2 * (length + width);
        } else {
            throw new IllegalArgumentException("Invalid calculation type. Use 'area' or 'perimeter'.");
        }
    }

    /**
     * Task 3: Display output in a formatted manner
     * @param length The length of the rectangle
     * @param width The width of the rectangle
     * @param area The calculated area
     * @param perimeter The calculated perimeter
     */
    public static void displayResults(double length, double width, double area, double perimeter) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("RECTANGLE CALCULATION RESULTS");
        System.out.println("=".repeat(50));
        System.out.printf("Length: %.2f units%n", length);
        System.out.printf("Width:  %.2f units%n", width);
        System.out.println("-".repeat(50));
        System.out.printf("Area:      %.2f square units%n", area);
        System.out.printf("Perimeter: %.2f units%n", perimeter);
        System.out.println("=".repeat(50));
    }
}