package com.jpmc.midascore.component;

import com.jpmc.midascore.entity.TransactionRecord;
import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.foundation.Incentive;
import com.jpmc.midascore.foundation.Transaction;
import com.jpmc.midascore.repository.TransactionRepository;
import com.jpmc.midascore.repository.UserRepository;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@Component
public class DatabaseConduit {

    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;
    private final RestTemplate restTemplate;

    public DatabaseConduit(UserRepository userRepository,
                           TransactionRepository transactionRepository,
                           RestTemplate restTemplate) {
        this.userRepository = userRepository;
        this.transactionRepository = transactionRepository;
        this.restTemplate = restTemplate;
    }

    // REQUIRED BY TESTS
    public void save(UserRecord user) {
        userRepository.save(user);
    }

    public void process(Transaction transaction) {

        Optional<UserRecord> senderOpt =
                userRepository.findById(transaction.getSenderId());

        Optional<UserRecord> recipientOpt =
                userRepository.findById(transaction.getRecipientId());

        if (senderOpt.isEmpty() || recipientOpt.isEmpty()) {
            return;
        }

        UserRecord sender = senderOpt.get();
        UserRecord recipient = recipientOpt.get();

        if (sender.getBalance() < transaction.getAmount()) {
            return;
        }

        Incentive incentive = restTemplate.postForObject(
                "http://localhost:8080/incentive",
                transaction,
                Incentive.class
        );

        double incentiveAmount =
                incentive != null ? incentive.getAmount() : 0.0;

        sender.setBalance(
                (float) (sender.getBalance() - transaction.getAmount())
        );
        recipient.setBalance(
                (float) (
                        recipient.getBalance()
                                + transaction.getAmount()
                                + incentiveAmount
                )
        );

        userRepository.save(sender);
        userRepository.save(recipient);

        transactionRepository.save(
                new TransactionRecord(
                        transaction.getSenderId(),
                        transaction.getRecipientId(),
                        transaction.getAmount(),
                        incentiveAmount
                )
        );
    }
}