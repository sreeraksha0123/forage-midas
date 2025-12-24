ackage com.jpmc.midascore.component;

import com.jpmc.midascore.foundation.Transaction;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class IncentiveClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public float getIncentive(Transaction transaction) {
        return restTemplate
                .postForObject(
                        "http://localhost:8080/incentive",
                        transaction,
                        Float.class
                );
    }
}
