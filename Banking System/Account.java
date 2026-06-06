import java.util.ArrayList;
import java.util.List;

abstract class Account {

    public static final String CHECKING = "CHECKING";
    public static final String SAVINGS = "SAVINGS";
    protected long accountNumber;
    protected double balance;
    protected List<Transaction> transactionList;

    /**
     * constructor1.
     */
    public Account() {
        transactionList = new ArrayList<>();
    }

    /**
     * constructor2.
     */
    public Account(long accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        transactionList = new ArrayList<>();
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    /**
     * đang trừ tiền.
     */
    public void doWithdrawing(double amount) throws BankException {
        if (amount < 0) {
            throw new InvalidFundingAmountException(amount);
        }
        if (amount > balance) {
            throw new InsufficientFundsException(amount);
        }
        this.balance -= amount;
    }

    /**
     * đang cộng tiền.
     */
    public void doDepositing(double amount) throws BankException {
        if (amount < 0) {
            throw new InvalidFundingAmountException(amount);
        }
        this.balance += amount;
    }

    public abstract void withdraw(double amount);

    public abstract void deposit(double amount);

    /**
     * tạo danh sách giao dịch.
     */
    public String getTransactionHistory() {
        StringBuilder res = new StringBuilder();
        res.append("Lịch sử giao dịch của tài khoản " + String.valueOf(accountNumber) + ":\n");
        for (int i = 0; i < transactionList.size(); i++) {
            res.append(transactionList.get(i).getTransactionSummary() + "\n");
        }
        return res.toString();
    }

    /**
     * thêm giao dịch.
     */
    public void addTransaction(Transaction transaction) {
        transactionList.add(transaction);
    }

    /**
     * kiểm tra 2 tk có giống nhau ko.
     */
    public boolean equals(Object o) {
        if (o instanceof Account) {
            return ((Account) o).accountNumber == this.accountNumber;
        }
        return false;
    }
}
