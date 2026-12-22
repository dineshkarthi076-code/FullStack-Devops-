import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

public class Week12AccountRegistryDemo {

    record AccountSummary(String accountNumber, String holderName, double balance, boolean active) {}

    public static void main(String[] args) {
        List<AccountSummary> accounts = new ArrayList<>();
        accounts.add(new AccountSummary("SB101", "Karthi", 11500.0, true));
        accounts.add(new AccountSummary("CA201", "Karthi Enterprises", 2000.0, true));
        accounts.add(new AccountSummary("SB102", "Old Account", 0.0, false));

        Iterator<AccountSummary> iterator = accounts.iterator();
        while (iterator.hasNext()) {
            AccountSummary acc = iterator.next();
            if (!acc.active()) {
                iterator.remove();
            }
        }

        Optional<AccountSummary> found = findByNumber(accounts, "CA201");
        found.ifPresent(acc -> System.out.println("Found: " + acc));

        List<AccountSummary> snapshot = List.copyOf(accounts);
        System.out.println("Active count: " + snapshot.size());
    }

    private static Optional<AccountSummary> findByNumber(List<AccountSummary> accounts, String number) {
        for (AccountSummary acc : accounts) {
            if (acc.accountNumber().equals(number)) {
                return Optional.of(acc);
            }
        }
        return Optional.empty();
    }
}