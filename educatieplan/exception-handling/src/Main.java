import java.util.Scanner;

public class Main {
    public static final double DIVIDEND_AMOUNT = 10;

    public static void main(String[] args) {
        // Exception handling is used to check for compile time and runtime exceptions
        int[] ints = {0, 1, 6, 34};
        handledPrinter(ints);
        unhandledPrinter(ints);
    }

    private static void unhandledPrinter(int[] numbers) {
        System.out.println("calling unhandledPrinter...\n");
        // Will throw an exception because of the additional index
        for (int index = 0; index < numbers.length + 1; index++) {
            System.out.println(numbers[index]);
        }
    }

    // thrown exception handling can be outsourced to method caller
    // private static void handledPrinter(int[] numbers) throws Exception {
    private static void handledPrinter(int[] numbers) {
        System.out.println("calling handledPrinter...\n");
        try {
            for (int index = 0; index < numbers.length + 1; index++) {
                System.out.println(numbers[index]);
            }
        } catch (Exception exception) {
            // Exceptions will be handled accordingly when thrown
            System.out.println("Failed to print number.");
            System.out.printf("Caught exception: %s.\n", exception.getMessage());
        // catching is stackable:
        // } catch (AnotherException exception) {
        } finally {
            System.out.println("Finally block will always execute.");
        }
    }
}