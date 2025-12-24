package com.jpmc.midascore.component;

import com.jpmc.midascore.foundation.Transaction;
import org.springframework.stereotype.Component;

@Component
public class IncentiveClient {
    public float getIncentive(Transaction transaction) {
        return 0.0f;
    }
}