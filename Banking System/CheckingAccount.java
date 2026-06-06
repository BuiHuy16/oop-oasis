import java.util.ArrayList;

public class CheckingAccount extends Account {

    /**
     * constructor.
     */
    public CheckingAccount(long accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        transactionList = new ArrayList<>();
    }

    @Override
    public void withdraw(double amount) {
        try {
            double initialBalance = getBalance();
            doWithdrawing(amount); 
            double finalBalance = getBalance();
            Transaction transaction = new Transaction(
                    Transaction.TYPE_WITHDRAW_CHECKING,
                    amount, initialBalance, finalBalance);
            addTransaction(transaction);
        } catch (BankException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void deposit(double amount) {
        try {
            double initialBalance = getBalance();
            doDepositing(amount); 
            double finalBalance = getBalance();
            Transaction transaction = new Transaction(
                    Transaction.TYPE_DEPOSIT_CHECKING,
                    amount, initialBalance, finalBalance);
            addTransaction(transaction);
        } catch (BankException e) {
            System.out.println(e.getMessage());
        }
    }
}