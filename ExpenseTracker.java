import java.io.*;
import java.util.*;

class Expense {
    String date;
    String category;
    double amount;
    String description;

    Expense(String date, String category, double amount, String description) {
        this.date = date;
        this.category = category;
        this.amount = amount;
        this.description = description;
    }

    @Override
    public String toString() {
        return date + "," + category + "," + amount + "," + description;
    }
}

public class ExpenseTracker {
    private static final String FILE_NAME = "expenses.txt";
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Total Expense");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addExpense();
                    break;
                case 2:
                    viewExpenses();
                    break;
                case 3:
                    totalExpense();
                    break;
                case 4:
                    System.out.println("Thank you for using Expense Tracker!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void addExpense() {
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            System.out.print("Enter date (DD-MM-YYYY): ");
            String date = sc.nextLine();

            System.out.print("Enter category: ");
            String category = sc.nextLine();

            System.out.print("Enter amount: ");
            double amount = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter description: ");
            String desc = sc.nextLine();

            Expense expense = new Expense(date, category, amount, desc);
            fw.write(expense.toString() + "\n");

            System.out.println("Expense added successfully!");
        } catch (IOException e) {
            System.out.println("Error saving expense.");
        }
    }

    private static void viewExpenses() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            System.out.println("\nDate | Category | Amount | Description");
            System.out.println("--------------------------------------");
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println(data[0] + " | " + data[1] + " | " + data[2] + " | " + data[3]);
            }
        } catch (IOException e) {
            System.out.println("No expenses found.");
        }
    }

    private static void totalExpense() {
        double total = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                total += Double.parseDouble(data[2]);
            }
            System.out.println("\nTotal Expense: ₹" + total);
        } catch (IOException e) {
            System.out.println("Error reading expenses.");
        }
    }
}
