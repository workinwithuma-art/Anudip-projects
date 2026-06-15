import java.util.Scanner;

public class Main {

    static class Expense {
        String category;
        double amount;

        Expense(String category, double amount) {
            this.category = category;
            this.amount = amount;
        }

        void display() {
            System.out.println("Category: " + category);
            System.out.println("Amount: ₹" + amount);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Expense[] expenses = new Expense[50];
        int count = 0;

        System.out.print("Enter your total travel budget: ₹");
        double budget = sc.nextDouble();
        sc.nextLine();

        int choice;

        do {
            System.out.println("\n===== TRAVEL BUDGET PLANNER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Search Expense");
            System.out.println("4. Total Spending");
            System.out.println("5. Budget Status");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter expense category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter amount: ₹");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    expenses[count++] = new Expense(category, amount);

                    System.out.println("Expense Added Successfully!");
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No expenses found.");
                    } else {
                        for (int i = 0; i < count; i++) {
                            System.out.println("\nExpense " + (i + 1));
                            expenses[i].display();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter category to search: ");
                    String search = sc.nextLine();

                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (expenses[i].category.equalsIgnoreCase(search)) {
                            expenses[i].display();
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Expense not found.");
                    }
                    break;

                case 4:
                    double total = 0;

                    for (int i = 0; i < count; i++) {
                        total += expenses[i].amount;
                    }

                    System.out.println("Total Spending = ₹" + total);
                    break;

                case 5:
                    double spent = 0;

                    for (int i = 0; i < count; i++) {
                        spent += expenses[i].amount;
                    }

                    if (spent > budget) {
                        System.out.println("Budget Exceeded by ₹" + (spent - budget));
                    } else {
                        System.out.println("Remaining Budget = ₹" + (budget - spent));
                    }
                    break;

                case 6:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}