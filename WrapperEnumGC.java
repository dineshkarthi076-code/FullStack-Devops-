import java.util.Scanner;

enum AccountType {
    SAVINGS(4.5),
    CURRENT(0.0);

    private final double interestRate;

    AccountType(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }
}

class TempObject {
    private String name;

    TempObject(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "TempObject{" + name + "}";
    }
}

public class WrapperEnumGC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter a numeric string (e.g., 250): ");
        String numStr = sc.nextLine();

        Integer boxedValue = Integer.valueOf(numStr); 
        int primitiveValue = boxedValue;                
        int doubled = primitiveValue * 2;
        Integer resultBoxed = doubled;                 

        System.out.println("Parsed Integer : " + boxedValue);
        System.out.println("Doubled Value  : " + resultBoxed);


        System.out.print("\nChoose account type (1 = SAVINGS, 2 = CURRENT): ");
        int choice = sc.nextInt();

        AccountType selectedType = (choice == 1) ? AccountType.SAVINGS : AccountType.CURRENT;
        System.out.println("Selected Type  : " + selectedType);
        System.out.println("Interest Rate  : " + selectedType.getInterestRate() + "%");


        TempObject temp = new TempObject("Temporary-Session");
        System.out.println("\nCreated object : " + temp);
        temp = null; 
        System.gc();   
        System.out.println("Reference set to null; eligible for Garbage Collection.");

        sc.close();
    }
}