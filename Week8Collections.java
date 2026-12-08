import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Week8Collections {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        ArrayList<String> topics = new ArrayList<>();

        System.out.print("How many topics do you want to add? ");
        int topicCount = scanner.nextInt();
        scanner.nextLine(); // Consume leftover newline

        for (int i = 1; i <= topicCount; i++) {
            System.out.print("Enter topic " + i + ": ");
            String topic = scanner.nextLine();
            topics.add(topic);
        }

        System.out.println("\n--- Saved Topics (ArrayList) ---");
        for (int i = 0; i < topics.size(); i++) {
            System.out.println((i + 1) + ". " + topics.get(i));
        }


        HashMap<Integer, Integer> marksMap = new HashMap<>();

        System.out.print("\nHow many student records do you want to enter? ");
        int recordCount = scanner.nextInt();

        for (int i = 1; i <= recordCount; i++) {
            System.out.print("Enter Roll Number for student " + i + ": ");
            int rollNo = scanner.nextInt();

            System.out.print("Enter Marks for Roll " + rollNo + ": ");
            int marks = scanner.nextInt();

            marksMap.put(rollNo, marks);
        }


        System.out.print("\nEnter a Roll Number to check marks: ");
        int searchRoll = scanner.nextInt();

        if (marksMap.containsKey(searchRoll)) {
            System.out.println("Roll " + searchRoll + " Marks = " + marksMap.get(searchRoll));
        } else {
            System.out.println("Roll " + searchRoll + " not found.");
        }


        System.out.println("\n--- All Student Marks (HashMap) ---");
        for (Integer roll : marksMap.keySet()) {
            System.out.println("Roll " + roll + " -> " + marksMap.get(roll));
        }

        scanner.close();
    }
}