import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Bank {
    
    private List<Customer> customerList;

    /**
     * constructor.
     */
    public Bank() {
        customerList = new ArrayList<>();
    }

    public List<Customer> getCustomerList() {
        return customerList;
    }

    /**
     * đọc danh sách khách hàng.
     */
    public void readCustomerList(InputStream input) {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(input))) {
            String line;
            Customer currentCustomer = null;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\\s+");
                if (parts.length >= 2 && parts[parts.length - 1].matches("\\d{9}")) {
                    StringBuilder nameBuilder = new StringBuilder();
                    for (int i = 0; i < parts.length - 1; i++) {
                        nameBuilder.append(parts[i]).append(" ");
                    }
                    String fullName = nameBuilder.toString().trim();
                    long idNumber = Long.parseLong(parts[parts.length - 1]);
                    currentCustomer = new Customer(idNumber, fullName);
                    customerList.add(currentCustomer);
                } else if (parts.length == 3 && parts[0].matches("\\d{10}")) {
                    if (currentCustomer != null) {
                        long accountNumber = Long.parseLong(parts[0]);
                        String accountType = parts[1];
                        double balance = Double.parseDouble(parts[2]);
                        if (Account.CHECKING.equals(accountType)) {
                            currentCustomer.addAccount(new CheckingAccount(accountNumber, balance));
                        } else if (Account.SAVINGS.equals(accountType)) {
                            currentCustomer.addAccount(new SavingsAccount(accountNumber, balance));
                        }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * In danh sách khách hàng theo idOrder.
     */
    public String getCustomersInfoByIdOrder() {
        StringBuilder res = new StringBuilder();
        List<Customer> tmp = new ArrayList<>(customerList);
        Collections.sort(tmp, Comparator.comparing(Customer::getIdNumber));
        for (Customer c : tmp) {
            res.append(c.getCustomerInfo());
        }
        return res.toString();
    }

    /**
     * In danh sách khách hàng theo nameOrder.
     */
    public String getCustomersInfoByNameOrder() {
        StringBuilder res = new StringBuilder();
        List<Customer> tmp = new ArrayList<>(customerList);
        Collections.sort(tmp, Comparator.comparing(Customer::getFullName));
        for (Customer c : tmp) {
            res.append(c.getCustomerInfo());
        }
        return res.toString();
    }
}
