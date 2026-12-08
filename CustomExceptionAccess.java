import java.util.Scanner;


class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    }
}

class WalletAccessDemo {
    public String publicTag = "PUBLIC_WALLET";
    protected String protectedNote = "PROTECTED_AUDIT_NOTE";
    String defaultBatch = "DEFAULT_PACKAGE_BATCH";
    private double balance;

    public WalletAccessDemo(double initialBalance) {
        this.balance = initialBalance;
    }

    public void withdraw(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than 0.");
        }
        if (amount > balance) {
            throw new InvalidAmountException("Insufficient balance! Available: ₹" + balance);
        }
        balance -= amount;
        System.out.println("Withdrawn ₹" + amount + ". Remaining Balance: ₹" + balance);
    }

    public void showAccessScopes() {
        System.out.println("\n--- Access Modifier Visibility Inside Class ---");
        System.out.println("public    : " + publicTag);
        System.out.println("protected : " + protectedNote);
        System.out.println("default   : " + defaultBatch);
        System.out.println("private   : ₹" + balance);
    }
}

public class CustomExceptionAccess {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        WalletAccessDemo wallet = new WalletAccessDemo(5000.0);

        wallet.showAccessScopes();

        System.out.print("\nEnter amount to withdraw (Balance is ₹5000): ");
        double amt = sc.nextDouble();

        try {
            wallet.withdraw(amt);
        } catch (InvalidAmountException e) {
            System.out.println("Custom Exception Caught -> " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}