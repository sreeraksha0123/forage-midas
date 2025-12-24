ackage com.jpmc.midascore.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class UserRecord {

    @Id
    private long userId;

    private float balance;

    protected UserRecord() {
    }

    public UserRecord(long userId, float balance) {
        this.userId = userId;
        this.balance = balance;
    }

    public long getUserId() {
        return userId;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }
}
