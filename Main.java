import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Account account = new Account();
        ReportGenerator report = new ReportGenerator();

        while (true) {

            System.out.println("\n===== PERSONAL FINANCE TRACKER =====");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View Report");
            System.out.println("4. View Balance");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter income amount: ");
                    double income = sc.nextDouble();

                    System.out.print("Enter category: ");
                    String incCategory = sc.next();

                    account.addTransaction(new Income(income, incCategory, "today"));
                    System.out.println("Income added!");
                    break;

                case 2:
                    System.out.print("Enter expense amount: ");
                    double expense = sc.nextDouble();

                    System.out.print("Enter category: ");
                    String expCategory = sc.next();

                    account.addTransaction(new Expense(expense, expCategory, "today"));
                    System.out.println("Expense added!");
                    break;

                case 3:
                    report.generateReport(account);
                    break;

                case 4:
                    System.out.println("Balance: Rs." + account.getBalance());
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}