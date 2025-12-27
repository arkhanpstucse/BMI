import java.util.Scanner;

public class RectangleCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double length = getPositiveDouble(scanner, "Enter the rectangle length: ");
        double width  = getPositiveDouble(scanner, "Enter the rectangle width:  ");

        // Single method used for both computations
        double area = calculate("AREA", length, width);
        double perimeter = calculate("PERIMETER", length, width);

        displayResults(length, width, area, perimeter);

        scanner.close();
    }

    /**
     * Repeatedly prompts the user until they enter a non-negative numeric value.
     */
    private static double getPositiveDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                scanner.nextLine(); // consume end-of-line
                if (value < 0) {
                    System.out.println("Negative values are not allowed. Please enter a non-negative number.");
                } else {
                    return value;
                }
            } else {
                // non-numeric token entered
                System.out.println("Invalid input. Please enter a numeric value.");
                scanner.nextLine(); // consume the invalid token / line
            }
        }
    }

    /**
     * Single calculation method that returns either AREA or PERIMETER
     * depending on the supplied type string.
     */
    private static double calculate(String type, double length, double width) {
        if ("AREA".equalsIgnoreCase(type)) {
            return length * width;
        } else if ("PERIMETER".equalsIgnoreCase(type)) {
            return 2.0 * (length + width);
        } else {
            throw new IllegalArgumentException("Unsupported calculation type: " + type);
        }
    }

    /**
     * Nicely formatted output of dimensions and results.
     */
    private static void displayResults(double length, double width, double area, double perimeter) {
        System.out.println("\nRectangle dimensions:");
        System.out.printf("  Length    : %.2f%n", length);
        System.out.printf("  Width     : %.2f%n", width);

        System.out.println("\nCalculated values:");
        System.out.printf("  Area      : %.2f%n", area);
        System.out.printf("  Perimeter : %.2f%n", perimeter);
    }
}