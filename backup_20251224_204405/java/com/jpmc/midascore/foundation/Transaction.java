ackage com.jpmc.midascore.foundation;

public class Transaction {

    private long userId;
    private float amount;

    // REQUIRED: default constructor
    public Transaction() {
    }

    // REQUIRED: constructor used by tests
    public Transaction(long userId, float amount) {
        this.userId = userId;
        this.amount = amount;
    }

    // 🔴 THIS WAS MISSING — REQUIRED BY DatabaseConduit
    public long getUserId() {
        return userId;
    }

    public float getAmount() {
        return amount;
    }
}
