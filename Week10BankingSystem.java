import java.util.Scanner;

enum AccountCategory {
    SAVINGS,
    CURRENT
}

class BankAccount {
    private final String accountNumber;
    private final String holderName;
    private final AccountCategory category;
    protected double balance;

    public BankAccount(String accountNumber, String holderName, AccountCategory category, double initialBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.category = category;
        this.balance = Math.max(0.0, initialBalance);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public AccountCategory getCategory() {
        return category;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than zero.");
            return;
        }
        balance += amount;
        System.out.println("Deposited ₹" + amount + " successfully.");
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
            return false;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance!");
            return false;
        }
        balance -= amount;
        System.out.println("Withdrawn ₹" + amount + " successfully.");
        return true;
    }

    public void showDetails() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account No : " + accountNumber);
        System.out.println("Holder     : " + holderName);
        System.out.println("Type       : " + category);
        System.out.println("Balance    : ₹" + balance);
    }
}

class SavingsAccount extends BankAccount {
    private final double annualInterestRate;

    public SavingsAccount(String accountNumber, String holderName, double initialBalance, double annualInterestRate) {
        super(accountNumber, holderName, AccountCategory.SAVINGS, initialBalance);
        this.annualInterestRate = annualInterestRate;
    }

    public void addMonthlyInterest() {
        double monthlyInterest = (balance * annualInterestRate) / (100.0 * 12.0);
        balance += monthlyInterest;
        System.out.printf("Monthly interest of ₹%.2f credited.%n", monthlyInterest);
    }

    @Override
    public void showDetails() {
        super.showDetails();
        System.out.println("Interest   : " + annualInterestRate + "% p.a.");
    }
}

class CurrentAccount extends BankAccount {
    private final double overdraftLimit;

    public CurrentAccount(String accountNumber, String holderName, double initialBalance, double overdraftLimit) {
        super(accountNumber, holderName, AccountCategory.CURRENT, initialBalance);
        this.overdraftLimit = Math.max(0.0, overdraftLimit);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
            return false;
        }
        double maxAllowed = balance + overdraftLimit;
        if (amount > maxAllowed) {
            System.out.println("Exceeds balance + overdraft limit (Max available: ₹" + maxAllowed + ")");
            return false;
        }
        balance -= amount;
        System.out.println("Withdrawn ₹" + amount + " (Overdraft limit: ₹" + overdraftLimit + ").");
        return true;
    }

    @Override
    public void showDetails() {
        super.showDetails();
        System.out.println("Overdraft  : ₹" + overdraftLimit);
    }
}

class BankService {
    private BankAccount activeAccount;

    public void createAccount(Scanner sc) {
        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();

        System.out.print("Enter Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance (₹): ");
        double initBal = sc.nextDouble();

        System.out.println("Select Account Type: 1. Savings  2. Current");
        System.out.print("Choice: ");
        int typeChoice = sc.nextInt();
        sc.nextLine();

        if (typeChoice == 1) {
            System.out.print("Enter Annual Interest Rate (%): ");
            double rate = sc.nextDouble();
            sc.nextLine();
            activeAccount = new SavingsAccount(accNo, name, initBal, rate);
        } else {
            System.out.print("Enter Overdraft Limit (₹): ");
            double limit = sc.nextDouble();
            sc.nextLine();
            activeAccount = new CurrentAccount(accNo, name, initBal, limit);
        }
        System.out.println("Account created successfully!");
    }

    public boolean hasAccount() {
        if (activeAccount == null) {
            System.out.println("Create an account first (Option 1).");
            return false;
        }
        return true;
    }

    public void depositMoney(double amount) {
        if (hasAccount()) {
            activeAccount.deposit(amount);
        }
    }

    public void withdrawMoney(double amount) {
        if (hasAccount()) {
            activeAccount.withdraw(amount);
        }
    }

    public void applySpecialFeature() {
        if (!hasAccount()) {
            return;
        }
        if (activeAccount instanceof SavingsAccount sa) {
            sa.addMonthlyInterest();
        } else if (activeAccount instanceof CurrentAccount) {
            System.out.println("Current account uses overdraft limit during withdrawal.");
        }
    }

    public void printStatement() {
        if (hasAccount()) {
            activeAccount.showDetails();
        }
    }
}

public class Week10BankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankService bankService = new BankService();
        boolean running = true;

        while (running) {
            System.out.println("\n=== Console Banking System (Week 10) ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Apply Monthly Interest (Savings)");
            System.out.println("5. View Account Details");
            System.out.println("6. Exit");
            System.out.print("Enter option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> bankService.createAccount(sc);
                case 2 -> {
                    System.out.print("Enter deposit amount (₹): ");
                    double amt = sc.nextDouble();
                    sc.nextLine();
                    bankService.depositMoney(amt);
                }
                case 3 -> {
                    System.out.print("Enter withdrawal amount (₹): ");
                    double amt = sc.nextDouble();
                    sc.nextLine();
                    bankService.withdrawMoney(amt);
                }
                case 4 -> bankService.applySpecialFeature();
                case 5 -> bankService.printStatement();
                case 6 -> {
                    running = false;
                    System.out.println("Thank you for using Console Banking System!");
                }
                default -> System.out.println("Invalid option! Choose 1 to 6.");
            }
        }

        sc.close();
    }
}