import java.util.Scanner;

public class Week2ControlFlow {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. User input & Explicit Type Casting
        System.out.print("Enter your exam score in decimal (e.g., 87.6): ");
        double rawScore = scanner.nextDouble();
        int roundedScore = (int) rawScore; // Narrowing cast: decimal cut aagidum (87.6 -> 87)
        System.out.println("Rounded Integer Score: " + roundedScore);

        
        if (roundedScore >= 85) {
            System.out.println("Result: Distinction!");
        } else if (roundedScore >= 50) {
            System.out.println("Result: Pass!");
        } else {
            System.out.println("Result: Needs more practice.");
        }


        System.out.print("\nChoose a practice mode (1 = Multiplication Table, 2 = Sum of N numbers): ");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1 -> {
                System.out.print("Enter which table you want (e.g., 5): ");
                int num = scanner.nextInt();
                for (int i = 1; i <= 10; i++) {
                    System.out.println(num + " x " + i + " = " + (num * i));
                }
            }
            case 2 -> {
                System.out.print("Enter N (e.g., 10): ");
                int n = scanner.nextInt();
                int sum = 0;
                int i = 1;
                while (i <= n) {
                    sum += i;
                    i++;
                }
                System.out.println("Sum from 1 to " + n + " = " + sum);
            }
            default -> System.out.println("Invalid choice! Enter 1 or 2.");
        }

        scanner.close();
    }
}