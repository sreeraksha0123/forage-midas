ackage com.jpmc.midascore.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class TransactionRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private long userId;
    private float amount;
    private float incentive;

    protected TransactionRecord() {
    }

    public TransactionRecord(long userId, float amount, float incentive) {
        this.userId = userId;
        this.amount = amount;
        this.incentive = incentive;
    }

    public long getUserId() {
        return userId;
    }

    public float getAmount() {
        return amount;
    }

    public float getIncentive() {
        return incentive;
    }
}
