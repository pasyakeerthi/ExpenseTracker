import java.io.Serializable;

public class Expense implements Serializable {

    String month;
    String category;
    double amount;

    public Expense(String month,String category,double amount){
        this.month=month;
        this.category=category;
        this.amount=amount;
    }
}