
 import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class MessBillApp {
    static class Expense {
        final String payer;
        final double amount;
        final String note;

        Expense(String payer, double amount, String note) {
            this.payer = payer;
            this.amount = amount;
            this.note = note;
        }
    }

    static class PersonBalance {
        final String name;
        double amount;

        PersonBalance(String name, double amount) {
            this.name = name;
            this.amount = amount;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number of members: ");
        int n = Integer.parseInt(sc.nextLine().trim());
        List<String> members = new ArrayList<>();
        Map<String, Double> balances = new HashMap<>();

        for (int i = 0; i < n; i++) {
            System.out.print("Member " + (i + 1) + " name: ");
            String name = sc.nextLine().trim();
            members.add(name);
            balances.put(name, 0.0);
        }

        System.out.print("Number of expenses: ");
        int eCount = Integer.parseInt(sc.nextLine().trim());
        List<Expense> expenses = new ArrayList<>();
        double total = 0.0;

        for (int i = 0; i < eCount; i++) {
            System.out.print("Payer: ");
            String payer = sc.nextLine().trim();
            System.out.print("Amount: ");
            double amount = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Note: ");
            String note = sc.nextLine().trim();

            expenses.add(new Expense(payer, amount, note));
            total += amount;

            double share = amount / n;
            balances.put(payer, balances.getOrDefault(payer, 0.0) + amount);
            for (String m : members) {
                balances.put(m, balances.getOrDefault(m, 0.0) - share);
            }
        }

        System.out.println("\n--- Expenses ---");
        for (Expense e : expenses) {
            System.out.printf("%s paid %.2f (%s)%n", e.payer, e.amount, e.note);
        }
        System.out.printf("Total: %.2f%n", total);

        System.out.println("\n--- Balances ---");
        for (String m : members) {
            System.out.printf("%s: %.2f%n", m, balances.get(m));
        }

        System.out.println("\n--- Who Owes Whom ---");
        List<PersonBalance> debtors = new ArrayList<>();
        List<PersonBalance> creditors = new ArrayList<>();

        for (Map.Entry<String, Double> entry : balances.entrySet()) {
            double val = Math.round(entry.getValue() * 100.0) / 100.0;
            if (val < -0.01) debtors.add(new PersonBalance(entry.getKey(), -val));
            else if (val > 0.01) creditors.add(new PersonBalance(entry.getKey(), val));
        }

        int i = 0, j = 0;
        while (i < debtors.size() && j < creditors.size()) {
            PersonBalance d = debtors.get(i);
            PersonBalance c = creditors.get(j);
            double settle = Math.min(d.amount, c.amount);
            System.out.printf("%s owes %s: %.2f%n", d.name, c.name, settle);

            d.amount -= settle;
            c.amount -= settle;
            if (d.amount <= 0.01) i++;
            if (c.amount <= 0.01) j++;
        }
        sc.close();
    }
}