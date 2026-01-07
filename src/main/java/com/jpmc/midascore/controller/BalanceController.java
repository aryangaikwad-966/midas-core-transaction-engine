package com.jpmc.midascore.controller;

import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.repository.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public class BalanceController {

    private final UserRepository userRepository;

    public BalanceController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/balance")
    public double getBalance(@RequestParam Long userId) {

        Optional<UserRecord> userOpt = userRepository.findById(userId);

        if (userOpt.isEmpty()) {
            return 0.0;
        }

        return userOpt.get().getBalance();
    }
}