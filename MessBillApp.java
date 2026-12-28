import java.util.Scanner;

public class MessBillApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Members count: ");
        int n = sc.nextInt();

        String[] names = new String[n];
        double[] paid = new double[n];
        double total = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Name & amount paid: ");
            names[i] = sc.next();
            paid[i] = sc.nextDouble();
            total += paid[i];
        }

        double share = total / n;
        System.out.printf("%nTotal: %.2f | Per Head: %.2f%n", total, share);
        for (int i = 0; i < n; i++) {
            double diff = paid[i] - share;
            System.out.printf("%s: %s %.2f%n", names[i], diff >= 0 ? "gets" : "owes", Math.abs(diff));
        }
        sc.close();
    }
}