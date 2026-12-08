import java.util.Scanner;


class Account {

    private String holderName;
    private double balance;

    Account(String holderName, double balance) {
        this.holderName = holderName;
        setBalance(balance); // Route through setter for validation
    }
    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Balance cannot be negative! Setting to ₹0.0");
            this.balance = 0.0;
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: ₹" + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }


    public void displaySummary() {
        System.out.println("\n--- Account Summary ---");
        System.out.println("Holder  : " + holderName);
        System.out.println("Balance : ₹" + balance);
    }
}


class SavingsAccount extends Account {
    private double interestRate;

    SavingsAccount(String holderName, double balance, double interestRate) {
        super(holderName, balance); // Calls Parent (Account) constructor first
        this.interestRate = interestRate;
    }

    public double calculateInterest() {
        return (getBalance() * interestRate) / 100.0;
    }


    @Override
    public void displaySummary() {
        super.displaySummary(); 
        System.out.println("Interest Rate (%) : " + interestRate + "%");
        System.out.println("Yearly Interest   : ₹" + calculateInterest());
    }
}

public class Week5OOPInheritance {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Initial Balance: ");
        double initialBalance = scanner.nextDouble();

        System.out.print("Enter Annual Interest Rate (e.g., 6.5): ");
        double rate = scanner.nextDouble();

t
        SavingsAccount savings = new SavingsAccount(name, initialBalance, rate);

        System.out.print("\nEnter deposit amount: ");
        double depositAmt = scanner.nextDouble();
        savings.deposit(depositAmt);


        savings.displaySummary();

        scanner.close();
    }
}