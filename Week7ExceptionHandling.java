import java.util.InputMismatchException;
import java.util.Scanner;

public class Week7ExceptionHandling {


    public static double calculatePerPersonShare(double totalBill, int peopleCount) {
        if (totalBill < 0) {
            throw new IllegalArgumentException("Bill amount cannot be negative!");
        }
        if (peopleCount <= 0) {
            throw new ArithmeticException("Number of people must be greater than 0!");
        }
        return totalBill / peopleCount;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter total bill amount (₹): ");
            double totalBill = scanner.nextDouble();

            System.out.print("Enter number of people to split with: ");
            int peopleCount = scanner.nextInt();

            double share = calculatePerPersonShare(totalBill, peopleCount);
            System.out.printf("Each person pays: ₹%.2f%n", share);

        } catch (InputMismatchException e) {

            System.out.println("Input Error: Please enter valid numbers only!");

        } catch (ArithmeticException | IllegalArgumentException e) {

            System.out.println("Logic Error: " + e.getMessage());

        } catch (Exception e) {

            System.out.println("Unexpected Error: " + e.getMessage());

        } finally {

            scanner.close();
            System.out.println("Cleanup complete: Scanner closed safely.");
        }
    }
}