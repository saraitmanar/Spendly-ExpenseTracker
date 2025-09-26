import org.w3c.dom.ls.LSOutput;

import java.sql.SQLOutput;
import java.util.*;

public class Tracker {
    private static List<Expense> expenses = new ArrayList<>();

    public static void main (String [] args){
        boolean run = true;
        Scanner scan = new Scanner(System.in);

        while (run){
            System.out.println(" Please select a menu option:");
            System.out.println("1. Add an expense");
            System.out.println("2. View expenses");
            System.out.println("3. View total expenses");
            int choice = scan.nextInt();
            scan.nextLine();

            switch (choice){
                case 1: AddExpense(scan);
                case 2: viewExpense();
                case 3: viewAllExpenses();
                case 4: run = false;
                default:
                    System.out.println("Invalid choice");
            }

        }
    }

    public static void AddExpense (Scanner scanning){
        System.out.println("Pls enter the amount you spent");
        double amount = scanning.nextDouble();
        scanning.nextLine();

        System.out.println("What date did you spend the $" + amount);
        String date = scanning.nextLine();
        scanning.nextLine();

        System.out.println("What is the category? (ex: Electronics, Restaurant, Subscriptions");
        String category = scanning.nextLine();
        scanning.nextLine();

            expenses.add(new Expense(amount, date, category));
        System.out.println("Thanks for adding your expense!");
    }

    public static void viewExpense(){
        if (expenses.isEmpty()){
           System.out.println("no expenses logged at the moment");
        } else {
            for (Expense e : expenses){
                System.out.println(e);
            }
                    }
    }

    public static void viewAllExpenses(){
        if (expenses.isEmpty()){
            System.out.println("no expenses logged at the moment");
        } else {
            for (Expense e : expenses){
                double total = 0;
                total += e.amount;
                System.out.println("You have spent a total of " + total);
            }
        }
    }
}
