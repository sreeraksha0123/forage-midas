package com.jpmc.midascore;

import com.jpmc.midascore.component.UserPopulator;
import com.jpmc.midascore.component.FileLoader;
import com.jpmc.midascore.foundation.Balance;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@TestPropertySource(properties = {
    "server.port=0"
})
public class SimpleBalanceTest {
    static final Logger logger = LoggerFactory.getLogger(SimpleBalanceTest.class);

    @Autowired
    private UserPopulator userPopulator;

    @Autowired
    private FileLoader fileLoader;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void test_balance_query() throws InterruptedException {
        userPopulator.populate();
        Thread.sleep(1000);
        
        logger.info("Testing balance queries...");
        for (int i = 0; i < 13; i++) {
            Balance balance = restTemplate.getForObject("/balance?userId=" + i, Balance.class);
            logger.info("User {} balance: {}", i, balance);
        }
    }
}