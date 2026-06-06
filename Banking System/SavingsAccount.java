import java.util.ArrayList;

public class SavingsAccount extends Account {
    
    /**
     * constructor.
     */
    public SavingsAccount(long accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        transactionList = new ArrayList<>();
    }

    @Override
    public void withdraw(double amount) {
        try {
            if (amount > 1000) {
                throw new BankException("Số tiền rút không được vượt quá $1000 mỗi lần");
            }
            if (balance - amount < 5000) {
                throw new BankException("Số dư sau khi rút phải còn ít nhất $5000");
            }
            double initialBalance = getBalance();
            doWithdrawing(amount); 
            double finalBalance = getBalance();
            Transaction transaction = new Transaction(
                    Transaction.TYPE_WITHDRAW_SAVINGS,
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
                    Transaction.TYPE_DEPOSIT_SAVINGS,
                    amount, initialBalance, finalBalance);
            addTransaction(transaction);
        } catch (BankException e) {
            System.out.println(e.getMessage());
        }
    }
}
