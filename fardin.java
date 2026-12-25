
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double a, b;

        System.out.print("Enter first number: ");
        a = input.nextDouble();

        System.out.print("Enter second number: ");
        b = input.nextDouble();

        System.out.println("Addition = " + (a + b));

        System.out.println("Subtraction = " + (a - b));

        System.out.println("Multiplication = " + (a * b));

        if (b != 0) {
            System.out.println("Division = " + (a / b));
        } else {
            System.out.println("Division is not possible.");
        }

        input.close();
    }
}
