ackage com.jpmc.midascore.controller;  // Should be controller, not component

import com.jpmc.midascore.foundation.Balance;
import com.jpmc.midascore.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

@RestController
public class BalanceController {

    private final UserRepository userRepository;

    public BalanceController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Query parameter version (what BalanceQuerier calls)
    @GetMapping("/balance")
    public Balance getBalance(@RequestParam long userId) {
        return userRepository.findById(userId)
                .map(user -> new Balance(user.getBalance()))
                .orElse(new Balance(0));
    }

    // Optional: Path variable version
    @GetMapping("/balance/{userId}")
    public Balance getBalanceByPath(@PathVariable long userId) {
        return getBalance(userId);
    }
}