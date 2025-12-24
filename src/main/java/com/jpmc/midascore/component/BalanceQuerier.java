package com.jpmc.midascore.component;

import com.jpmc.midascore.foundation.Balance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.context.ServletWebServerApplicationContext;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class BalanceQuerier {
    private final RestTemplate restTemplate;
    private final ServletWebServerApplicationContext webServerAppCtxt;
    
    @Autowired
    public BalanceQuerier(RestTemplate restTemplate, ServletWebServerApplicationContext webServerAppCtxt) {
        this.restTemplate = restTemplate;
        this.webServerAppCtxt = webServerAppCtxt;
    }
    
    public Balance query(Long userId) {
        int port = webServerAppCtxt.getWebServer().getPort();
        String url = "http://localhost:" + port + "/balance?userId=" + userId;
        return restTemplate.getForObject(url, Balance.class);
    }
}