import java.util.Scanner;


interface ReceiptGenerator {
    void printReceipt(double amount);
}


abstract class PaymentMethod {
    protected String providerName;

    PaymentMethod(String providerName) {
        this.providerName = providerName;
    }


    public void showProvider() {
        System.out.println("Payment Gateway : " + providerName);
    }


    public abstract void pay(double amount);
}


class UpiPayment extends PaymentMethod implements ReceiptGenerator {
    private String upiId;

    UpiPayment(String upiId) {
        super("BHIM UPI Instant");
        this.upiId = upiId;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " via UPI ID: " + upiId);
    }

    @Override
    public void printReceipt(double amount) {
        System.out.println("[UPI Receipt] " + upiId + " | Settled: ₹" + amount);
    }
}


class CardPayment extends PaymentMethod implements ReceiptGenerator {
    private String lastFourDigits;

    CardPayment(String lastFourDigits) {
        super("Visa / RuPay Card");
        this.lastFourDigits = lastFourDigits;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Card ending in " + lastFourDigits);
    }

    @Override
    public void printReceipt(double amount) {
        System.out.println("[Card Receipt] Card ****" + lastFourDigits + " | Charged: ₹" + amount);
    }
}

public class Week6Polymorphism {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter amount to pay (₹): ");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // Consume leftover newline after nextDouble()

        System.out.println("Choose payment method:");
        System.out.println("1. UPI");
        System.out.println("2. Card");
        System.out.print("Enter choice (1 or 2): ");
        int choice = scanner.nextInt();
        scanner.nextLine();


        PaymentMethod payment;
        ReceiptGenerator receipt;

        if (choice == 1) {
            System.out.print("Enter UPI ID (e.g., karthi@okaxis): ");
            String upiId = scanner.nextLine();
            UpiPayment upi = new UpiPayment(upiId);
            payment = upi;
            receipt = upi;
        } else if (choice == 2) {
            System.out.print("Enter last 4 digits of card (e.g., 4821): ");
            String digits = scanner.nextLine();
            CardPayment card = new CardPayment(digits);
            payment = card;
            receipt = card;
        } else {
            System.out.println("Invalid choice! Exiting.");
            scanner.close();
            return;
        }

        System.out.println("\n--- Processing Payment ---");
        payment.showProvider();
        payment.pay(amount);
        receipt.printReceipt(amount);

        scanner.close();
    }
}