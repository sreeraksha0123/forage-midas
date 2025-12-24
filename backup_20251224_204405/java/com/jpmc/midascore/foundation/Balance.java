ackage com.jpmc.midascore.foundation;

public class Balance {
    private float balance;

    // REQUIRED: No-argument constructor for Jackson
    public Balance() {
    }

    // Constructor
    public Balance(float balance) {
        this.balance = balance;
    }

    public float getBalance() {
        return balance;
    }

    // REQUIRED: Setter for Jackson deserialization
    public void setBalance(float balance) {
        this.balance = balance;
    }

    // The test expects just the number formatted to 2 decimal places
    @Override
    public String toString() {
        return String.format("%.2f", balance);
    }
}