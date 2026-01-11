import java.io.Serializable;

public class Bankaccount implements Serializable {

    int accountNumber;
    String holderName;
    double balance;

    public Bankaccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }
}
