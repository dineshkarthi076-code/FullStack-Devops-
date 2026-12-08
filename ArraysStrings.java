import java.util.Scanner;

public class ArraysStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter number of subjects (1D Array size): ");
        int n = sc.nextInt();
        int[] marks = new int[n];
        int total = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Enter mark " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
            total += marks[i];
        }
        System.out.println("Total Marks = " + total);


        int[][] grid = new int[2][2];
        System.out.println("\nEnter 4 values for a 2x2 Grid:");
        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 2; c++) {
                System.out.print("grid[" + r + "][" + c + "] = ");
                grid[r][c] = sc.nextInt();
            }
        }

        System.out.println("\n--- 2D Grid Output ---");
        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 2; c++) {
                System.out.print(grid[r][c] + " ");
            }
            System.out.println();
        }
        sc.nextLine(); // clear newline


        System.out.print("\nEnter a word or sentence: ");
        String inputText = sc.nextLine();

        String poolWord = "Java";
        String samePoolWord = "Java";
        String heapWord = new String("Java");

        System.out.println("poolWord == samePoolWord (same SCP ref): " + (poolWord == samePoolWord));
        System.out.println("poolWord == heapWord (different obj): " + (poolWord == heapWord));
        System.out.println("poolWord.equals(heapWord) (same value): " + poolWord.equals(heapWord));

        StringBuilder sb = new StringBuilder(inputText);
        sb.append(" | JDK 27");
        System.out.println("Modified with StringBuilder: " + sb.toString());
        System.out.println("Reversed text: " + sb.reverse().toString());

        sc.close();
    }
}