import java.util.ArrayList;
import java.util.List;

public class Customer {

    private long idNumber;
    private String fullName;
    private List<Account> accountList;

    /**
     * constructor1.
     */
    public Customer() {
        accountList = new ArrayList<>();
    }

    /**
     * constructor2.
     */
    public Customer(long idNumber, String fullName) {
        this.idNumber = idNumber;
        this.fullName = fullName;
        accountList = new ArrayList<>();
    }

    /**
     * lấy thông tin khách hàng.
     */
    public String getCustomerInfo() {
        StringBuilder res = new StringBuilder();
        res.append("Số CMND: " + idNumber 
            + ". Họ tên: " 
            + fullName 
            + ".\n");
            return res.toString();
    }

    /**
     * thêm tk.
     */
    public void addAccount(Account account) {
        accountList.add(account);
    }

    /**
     * xóa tk.
     */
    public void removeAccount(Account account) {
        accountList.remove(account);
    }

    public long getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(long idNumber) {
        this.idNumber = idNumber;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public List<Account> getAccountList() {
        return accountList;
    }
}
