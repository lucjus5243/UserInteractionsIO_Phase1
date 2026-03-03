import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Informative header line
        System.out.println("Project Week 1 - User Interactions and I/O - Lucas Justiniano");
        System.out.println("------------------------------------------------------------");

        // Welcome message
        System.out.println("Welcome to my console calculator!");
        System.out.println("You will first enter two integers to add.");
        System.out.println("Then you will enter two decimal numbers to subtract.");
        System.out.println();

        // Integer addition
        System.out.print("Enter first integer: ");
        int int1 = input.nextInt();

        System.out.print("Enter second integer: ");
        int int2 = input.nextInt();

        int intSum = int1 + int2;

        System.out.println("Result: " + int1 + " + " + int2 + " = " + intSum);
        System.out.println();

        // Floating-point subtraction
        System.out.print("Enter first decimal number: ");
        double double1 = input.nextDouble();

        System.out.print("Enter second decimal number: ");
        double double2 = input.nextDouble();

        double difference = double2 - double1;

        System.out.printf("Result: %.2f - %.2f = %.2f%n", double2, double1, difference);
        System.out.println();

        // Closing message
        System.out.println("Thank you for using my calculator!");
        System.out.println("Press Enter to exit.");

        input.close();
    }
}