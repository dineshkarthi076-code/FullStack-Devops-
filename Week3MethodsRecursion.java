import java.util.Scanner;

public class Week3MethodsRecursion {

       public static double calculateFinalPrice(double price, double discountPercent) {
        double discountAmount = (price * discountPercent) / 100.0; // Local scope variable
        double finalPrice = price - discountAmount;
        return finalPrice; // Sends result back to caller
    }


    public static void tryToDoubleValue(int num) {
        num = num * 2;
        System.out.println("Inside method, num = " + num);
    }

 
    public static long factorial(int n) {
        if (n <= 1) { // Base case: stops recursion so StackOverflowError won't happen
            return 1;
        }
        return n * factorial(n - 1); // Recursive call
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Part A: Price & Discount Method
        System.out.print("Enter product price: ");
        double price = scanner.nextDouble();

        System.out.print("Enter discount percentage (e.g., 10): ");
        double discount = scanner.nextDouble();

        double payable = calculateFinalPrice(price, discount);
        System.out.println("Final Payable Amount: ₹" + payable);

        // Part B: Pass-by-Value Check
        System.out.print("\nEnter a number to test pass-by-value: ");
        int original = scanner.nextInt();
        tryToDoubleValue(original);
        System.out.println("Outside method in main, original = " + original);


        System.out.print("\nEnter a positive number for factorial (e.g., 5): ");
        int factNum = scanner.nextInt();
        if (factNum < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            System.out.println(factNum + "! = " + factorial(factNum));
        }

        scanner.close();
    }
}