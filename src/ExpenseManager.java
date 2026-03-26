import java.util.*;
import java.io.*;

class ExpenseManager {

    List<Expense> expenses = new ArrayList<>();
    final String FILE_NAME = "expenses.txt";

    // Load data
    void load() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return;

            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                expenses.add(Expense.fromString(sc.nextLine()));
            }
            sc.close();
        } catch (Exception e) {
            System.out.println("Error loading file!");
        }
    }

    // Save data
    void save() {
        try {
            PrintWriter writer = new PrintWriter(FILE_NAME);
            for (Expense e : expenses) {
                writer.println(e.toFileString());
            }
            writer.close();
        } catch (Exception e) {
            System.out.println("Error saving file!");
        }
    }

    // Add
    void addExpense(double amount, String category, String date) {
        expenses.add(new Expense(amount, category, date));
        save();
    }

    // Show all
    void showAll() {
        if (expenses.isEmpty()) {
            System.out.println("No data!");
            return;
        }

        for (int i = 0; i < expenses.size(); i++) {
            System.out.println(i + ": " + expenses.get(i));
        }
    }

    // Delete
    void deleteExpense(int index) {
        if (index >= 0 && index < expenses.size()) {
            expenses.remove(index);
            save();
            System.out.println("Deleted successfully!");
        } else {
            System.out.println("Invalid index!");
        }
    }

    // Search by category
    void searchCategory(String category) {
        for (Expense e : expenses) {
            if (e.category.equalsIgnoreCase(category)) {
                System.out.println(e);
            }
        }
    }

    // Sort high to low
    void sortByAmountDesc() {
        expenses.sort((a, b) -> Double.compare(b.amount, a.amount));
        System.out.println("Sorted by highest expense!");
    }

    // Summary
    void showSummary() {
        double total = 0;
        Map<String, Double> map = new HashMap<>();

        for (Expense e : expenses) {
            total += e.amount;
            map.put(e.category, map.getOrDefault(e.category, 0.0) + e.amount);
        }

        System.out.println("\nCategory-wise:");
        for (String cat : map.keySet()) {
            System.out.println(cat + ": " + map.get(cat));
        }

        System.out.println("Total: " + total);
    }
}