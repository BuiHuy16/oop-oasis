import java.util.ArrayList;
import java.util.Locale;

public class Account {

    private double balance;
    private ArrayList<Transaction> transitionList;

    /**
     * constructor.
     */
    public Account() {
        transitionList = new ArrayList<>();
    }

    /**
     * ham nap tien.
     */
    private void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("So tien ban nap vao khong hop le!");
        }   else {
                balance += amount;
                Transaction tmp = new Transaction(Transaction.DEPOSIT, amount, balance);
                transitionList.add(tmp);
        }
    }

    /**
     * ham rut tien.
     */
    private void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("So tien ban rut ra khong hop le!");
        }   else if (amount > balance) {
            System.out.println("So tien ban rut vuot qua so du!");
        }   else {
            balance -= amount;
            Transaction tmp = new Transaction(Transaction.WITHDRAW, amount, balance);
            transitionList.add(tmp);
        }
    }

    /**
     * ham cap nhat giao dich.
     */
    public void addTransaction(double amount, String operation) {
        if (!operation.equals(Transaction.DEPOSIT) && !operation.equals(Transaction.WITHDRAW)) {
            System.out.println("Yeu cau khong hop le!");
        }   else if (operation.equals(Transaction.DEPOSIT)) {
            deposit(amount);
        }   else if (operation.equals(Transaction.WITHDRAW)) {
            withdraw(amount);
        }
    }

    /**
     * ham in lich su giao dich.
     */
    public void printTransaction() {
        for (int i = 0; i < transitionList.size(); i++) {
            if (transitionList.get(i).getOperation().equals(Transaction.DEPOSIT)) {
                System.out.printf(Locale.US, 
                "Giao dich %d: Nap tien $%.2f. So du luc nay: $%.2f.\n", 
                i + 1, 
                transitionList.get(i).getAmount(), 
                transitionList.get(i).getBalance());
            }   else {
                    System.out.printf(Locale.US, 
                    "Giao dich %d: Rut tien $%.2f. So du luc nay: $%.2f.\n", 
                    i + 1, 
                    transitionList.get(i).getAmount(), 
                    transitionList.get(i).getBalance());
            }
        }
    }
}
