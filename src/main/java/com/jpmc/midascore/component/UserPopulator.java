package com.jpmc.midascore.component;

import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class UserPopulator {
    private static final Logger logger = LoggerFactory.getLogger(UserPopulator.class);
    
    private final FileLoader fileLoader;
    private final UserRepository userRepository;
    
    public UserPopulator(FileLoader fileLoader, UserRepository userRepository) {
        this.fileLoader = fileLoader;
        this.userRepository = userRepository;
    }
    
    public void populate() {
        logger.info("Starting to populate users...");
        try {
            // 1. First load initial user balances from lkjhfgdsa.hjkl
            // File format: userId,balance (numeric IDs)
            String[] userData = fileLoader.loadStrings("/test_data/lkjhfgdsa.hjkl");
            logger.info("Loaded {} user records", userData.length);
            
            for (String userLine : userData) {
                String[] parts = userLine.split(",");
                if (parts.length >= 2) {
                    long userId = Long.parseLong(parts[0].trim());
                    float balance = Float.parseFloat(parts[1].trim());
                    userRepository.save(new UserRecord(userId, balance));
                    logger.info("Saved user {} with initial balance: {}", userId, balance);
                }
            }
            
            // 2. Process transactions from rueiwoqp.tyruei
            // Format: fromUserId, toUserId, amount
            String[] transactionData = fileLoader.loadStrings("/test_data/rueiwoqp.tyruei");
            logger.info("Processing {} transactions", transactionData.length);
            
            for (String transLine : transactionData) {
                String[] parts = transLine.split(",");
                if (parts.length >= 3) {
                    long fromUserId = Long.parseLong(parts[0].trim());
                    long toUserId = Long.parseLong(parts[1].trim());
                    float amount = Float.parseFloat(parts[2].trim());
                    
                    logger.info("Transaction: {} -> {} : {}", fromUserId, toUserId, amount);
                    
                    // Deduct from sender
                    UserRecord fromUser = userRepository.findById(fromUserId)
                        .orElse(new UserRecord(fromUserId, 0));
                    fromUser.setBalance(fromUser.getBalance() - amount);
                    userRepository.save(fromUser);
                    
                    // Add to receiver
                    UserRecord toUser = userRepository.findById(toUserId)
                        .orElse(new UserRecord(toUserId, 0));
                    toUser.setBalance(toUser.getBalance() + amount);
                    userRepository.save(toUser);
                }
            }
            
            logger.info("Finished processing all transactions");
            
        } catch (Exception e) {
            logger.error("Error in populate(): {}", e.getMessage(), e);
            // If files don't exist or have errors, create default users with 0 balance
            for (int i = 0; i < 13; i++) {
                userRepository.save(new UserRecord((long) i, 0.0f));
            }
            logger.info("Created default users with 0 balance");
        }
    }
}