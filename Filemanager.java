import java.io.*;
import java.util.ArrayList;

public class Filemanager {

    static String FILE_NAME = "expenses.dat";

    public static void saveExpenses(ArrayList<Expense> expenses) {

        try {
            ObjectOutputStream out =
                    new ObjectOutputStream(new FileOutputStream(FILE_NAME));

            out.writeObject(expenses);
            out.close();

        } catch (Exception e) {
            System.out.println("Error saving file");
        }
    }

    public static ArrayList<Expense> loadExpenses() {

        ArrayList<Expense> list = new ArrayList<>();

        try {
            ObjectInputStream in =
                    new ObjectInputStream(new FileInputStream(FILE_NAME));

            list = (ArrayList<Expense>) in.readObject();
            in.close();

        } catch (Exception e) {
            System.out.println("No previous data");
        }

        return list;
    }
}