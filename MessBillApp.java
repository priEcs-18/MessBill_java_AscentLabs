
 import java.util.*;

public class MessBillApp {
    record Expense(String payer, double amount, String note) {}

    public static void main(String[] args) {
        List<String> members = List.of("Priyansh", "Cool bhidu", "apun ka bhai", "srk");
        Map<String, String> canonical = new LinkedHashMap<>();
        Map<String, Double> balance = new LinkedHashMap<>();

        for (String m : members) {
            String key = m.trim().toLowerCase(Locale.ROOT);
            canonical.put(key, m);
            balance.put(key, 0.0);
        }

        List<Expense> expenses = List.of(
            new Expense("Priyansh", 20000.0, "Mess groceries"),
            new Expense("cool bhidu", 3000.0, "Monthly bill"),
            new Expense("Stranger", 500.0, "Rejected test"),
            new Expense("apun ka bhai", 3000.0, "House generic bill")
        );

        double total = 0.0;
        List<Expense> accepted = new ArrayList<>();
        for (Expense e : expenses) {
            String key = e.payer().trim().toLowerCase(Locale.ROOT);
            if (!balance.containsKey(key)) {
                System.out.println("Rejected unknown payer: " + e.payer() + " (" + e.note() + ")");
                continue;
            }
            accepted.add(new Expense(canonical.get(key), e.amount(), e.note()));
            balance.put(key, balance.get(key) + e.amount());
            total += e.amount();
        }

        double share = total / members.size();
        double sumBal = 0.0;
        for (String key : balance.keySet()) {
            double net = Math.round((balance.get(key) - share) * 100.0) / 100.0;
            balance.put(key, net);
            sumBal += net;
        }
        sumBal = Math.round(sumBal * 100.0) / 100.0;

        System.out.printf("Accepted total: %.2f | Per head: %.2f | Balance sum: %.2f%n", total, share, sumBal);
        for (Expense e : accepted) {
            System.out.printf(" - %s paid %.2f (%s)%n", e.payer(), e.amount(), e.note());
        }

        List<String> debtors = new ArrayList<>();
        List<String> creditors = new ArrayList<>();
        Map<String, Double> rem = new LinkedHashMap<>(balance);
        for (String key : balance.keySet()) {
            if (rem.get(key) < -0.005) debtors.add(key);
            if (rem.get(key) > 0.005) creditors.add(key);
        }

        int i = 0, j = 0;
        while (i < debtors.size() && j < creditors.size()) {
            String d = debtors.get(i), c = creditors.get(j);
            double amt = Math.min(-rem.get(d), rem.get(c));
            amt = Math.round(amt * 100.0) / 100.0;
            System.out.printf("%s owes %s %.2f%n", canonical.get(d), canonical.get(c), amt);
            rem.put(d, rem.get(d) + amt);
            rem.put(c, rem.get(c) - amt);
            if (Math.abs(rem.get(d)) < 0.01) i++;
            if (Math.abs(rem.get(c)) < 0.01) j++;
        }
    }
}