ackage com.jpmc.midascore.component;

import com.jpmc.midascore.foundation.Balance;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class BalanceQuerier {
    
    private final RestTemplate restTemplate;
    
    public BalanceQuerier(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
    
    public Balance query(Long userId) {
        String url = "http://localhost:33400/balance?userId=" + userId;
        return restTemplate.getForObject(url, Balance.class);
    }
}