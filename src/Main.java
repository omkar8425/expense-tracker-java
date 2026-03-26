import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();

        manager.load();

        while (true) {
            System.out.println("\n====== Expense Tracker ======");
            System.out.println("1. Add Expense");
            System.out.println("2. Show All");
            System.out.println("3. Delete Expense");
            System.out.println("4. Search by Category");
            System.out.println("5. Sort by Amount");
            System.out.println("6. Show Summary");
            System.out.println("7. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Category: ");
                    String category = sc.nextLine();

                    System.out.print("Date (YYYY-MM-DD): ");
                    String date = sc.nextLine();

                    manager.addExpense(amount, category, date);
                    break;

                case 2:
                    manager.showAll();
                    break;

                case 3:
                    System.out.print("Enter index to delete: ");
                    int index = sc.nextInt();
                    manager.deleteExpense(index);
                    break;

                case 4:
                    sc.nextLine();
                    System.out.print("Enter category: ");
                    String cat = sc.nextLine();
                    manager.searchCategory(cat);
                    break;

                case 5:
                    manager.sortByAmountDesc();
                    break;

                case 6:
                    manager.showSummary();
                    break;

                case 7:
                    System.out.println("👋 Exit");
                    return;

                default:
                    System.out.println("Invalid!");
            }
        }
    }
}