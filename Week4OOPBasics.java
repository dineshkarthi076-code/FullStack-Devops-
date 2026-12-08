import java.util.Scanner;


class BankAccount {
    
    String accountHolder;
    double balance;


    BankAccount() {
        this.accountHolder = "Guest";
        this.balance = 0.0;
    }


    BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder; // 'this.accountHolder' = instance field, 'accountHolder' = parameter
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("Deposited: ₹" + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }


    void withdraw(double amount) {
        if (amount > 0 && amount <= this.balance) {
            this.balance -= amount;
            System.out.println("Withdrawn: ₹" + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }


    void displayDetails() {
        System.out.println("\n--- Account Summary ---");
        System.out.println("Holder Name : " + this.accountHolder);
        System.out.println("Balance     : ₹" + this.balance);
    }
}

public class Week4OOPBasics {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Initial Balance: ");
        double initialBalance = scanner.nextDouble();


        BankAccount userAccount = new BankAccount(name, initialBalance);
        userAccount.displayDetails();

        System.out.print("\nEnter amount to deposit: ");
        double depositAmt = scanner.nextDouble();
        userAccount.deposit(depositAmt);

        System.out.print("Enter amount to withdraw: ");
        double withdrawAmt = scanner.nextDouble();
        userAccount.withdraw(withdrawAmt);


        userAccount.displayDetails();

        scanner.close();
    }
}