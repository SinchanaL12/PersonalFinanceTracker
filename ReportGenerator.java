import java.util.HashMap;

public class ReportGenerator {

    public void generateReport(Account account) {

        double income = 0;
        double expense = 0;

        HashMap<String, Double> categoryMap = new HashMap<>();

        for (Transaction t : account.getTransactions()) {

            if (t instanceof Income) {
                income += t.amount;
            } else if (t instanceof Expense) {
                expense += t.amount;
            }

            categoryMap.put(
                t.category,
                categoryMap.getOrDefault(t.category, 0.0) + t.amount
            );
        }

        System.out.println("\n===== MONTHLY REPORT =====");
        System.out.println("Total Income: " + income);
        System.out.println("Total Expense: " + expense);
        System.out.println("Net Savings: " + account.getBalance());

        System.out.println("\n--- Category-wise Summary ---");
        for (String cat : categoryMap.keySet()) {
            System.out.println(cat + " : " + categoryMap.get(cat));
        }
    }
}