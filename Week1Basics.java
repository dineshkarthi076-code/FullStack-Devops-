import java.util.Scanner;

public class Week1Basics {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Enter your full name: ");
        String name = scanner.nextLine();

       
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();


        System.out.print("Enter daily study hours (e.g., 2.5): ");
        double hours = scanner.nextDouble();

       
        boolean isConsistent = hours >= 2.0;

 
        System.out.println("\n--- Week 1 Profile Summary ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Daily Target: " + hours + " hrs");
        System.out.println("On Track (2+ hrs): " + isConsistent);

        scanner.close();
    }
}