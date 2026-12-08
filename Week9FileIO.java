import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Week9FileIO {
    public static void main(String[] args) {
        String filePath = "C:\\TosavePrograms\\study_log.txt";
        Scanner inputScanner = new Scanner(System.in);


        System.out.print("How many lines do you want to write to study_log.txt? ");
        int lineCount = inputScanner.nextInt();
        inputScanner.nextLine(); 

        System.out.print("Append to existing file? (true/false): ");
        boolean appendMode = inputScanner.nextBoolean();
        inputScanner.nextLine(); 
        try (FileWriter fw = new FileWriter(filePath, appendMode);
             PrintWriter pw = new PrintWriter(fw)) {

            for (int i = 1; i <= lineCount; i++) {
                System.out.print("Enter line " + i + ": ");
                String text = inputScanner.nextLine();
                pw.println(text);
            }
            System.out.println("\nSaved successfully to " + filePath);

        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }


        File file = new File(filePath);
        System.out.println("\n--- Reading Back From File ---");

        try (Scanner fileScanner = new Scanner(file)) {
            int lineNumber = 1;
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                System.out.println(lineNumber + ": " + line);
                lineNumber++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }

        inputScanner.close();
    }
}