import java.util.HashMap;

public class Bankservice {

    HashMap accounts;

    public Bankservice() {
        accounts = FileUtil.loadAccounts();
    }

    public void createAccount(int accNo, String name, double balance) {
        if (accounts.containsKey(accNo)) {
            System.out.println("Account already exists");
            return;
        }
        accounts.put(accNo, new Bankaccount(accNo, name, balance));
        FileUtil.saveAccounts(accounts);
        System.out.println("Account created successfully");
    }

    public void deposit(int accNo, double amount) {
        if (!accounts.containsKey(accNo)) {
            System.out.println("Account not found");
            return;
        }
        Bankaccount acc = (Bankaccount) accounts.get(accNo);
        acc.balance += amount;
        FileUtil.saveAccounts(accounts);
        System.out.println("Amount deposited");
    }

    public void withdraw(int accNo, double amount) {
        if (!accounts.containsKey(accNo)) {
            System.out.println("Account not found");
            return;
        }
        Bankaccount acc = (Bankaccount) accounts.get(accNo);
        if (acc.balance < amount) {
            System.out.println("Insufficient balance");
            return;
        }
        acc.balance -= amount;
        FileUtil.saveAccounts(accounts);
        System.out.println("Amount withdrawn");
    }

    public void viewAccount(int accNo) {
        if (!accounts.containsKey(accNo)) {
            System.out.println("Account not found");
            return;
        }
        Bankaccount acc = (Bankaccount) accounts.get(accNo);
        System.out.println("Account No: " + acc.accountNumber);
        System.out.println("Name: " + acc.holderName);
        System.out.println("Balance: ₹" + acc.balance);
    }
}
