import java.util.*;


public class Expense {
    String date;
    double amount;
    String category;


    public Expense (double amount, String date, String category){
        this.amount = amount;
        this.category=category;
        this.date=date;
    }

    public String toString() {
        return date + " - " + category + " - " + amount;
    }

}
