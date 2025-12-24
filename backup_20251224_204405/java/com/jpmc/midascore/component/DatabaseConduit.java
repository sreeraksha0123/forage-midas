ackage com.jpmc.midascore.component;

import com.jpmc.midascore.entity.TransactionRecord;
import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.foundation.Transaction;
import com.jpmc.midascore.repository.TransactionRecordRepository;
import com.jpmc.midascore.repository.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class DatabaseConduit {

    private final UserRepository userRepository;
    private final TransactionRecordRepository transactionRecordRepository;
    private final IncentiveClient incentiveClient;

    public DatabaseConduit(
            UserRepository userRepository,
            TransactionRecordRepository transactionRecordRepository,
            IncentiveClient incentiveClient
    ) {
        this.userRepository = userRepository;
        this.transactionRecordRepository = transactionRecordRepository;
        this.incentiveClient = incentiveClient;
    }

    public void process(Transaction transaction) {

        float incentive = incentiveClient.getIncentive(transaction);

        UserRecord user = userRepository
                .findById(transaction.getUserId())
                .orElse(new UserRecord(transaction.getUserId(), 0));

        user.setBalance(user.getBalance() + transaction.getAmount() + incentive);
        userRepository.save(user);

        TransactionRecord record = new TransactionRecord(
                transaction.getUserId(),
                transaction.getAmount(),
                incentive
        );

        transactionRecordRepository.save(record);
    }

    // ⚠️ REQUIRED FOR TESTS
    public void save(UserRecord user) {
        userRepository.save(user);
    }
}
