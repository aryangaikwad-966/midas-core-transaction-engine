package com.jpmc.midascore.entity;

import jakarta.persistence.*;

@Entity
public class TransactionRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long senderId;
    private Long recipientId;
    private double amount;
    private double incentive;

    public TransactionRecord() {}

    public TransactionRecord(Long senderId,
                             Long recipientId,
                             double amount,
                             double incentive) {
        this.senderId = senderId;
        this.recipientId = recipientId;
        this.amount = amount;
        this.incentive = incentive;
    }

    public Long getId() {
        return id;
    }

    public Long getSenderId() {
        return senderId;
    }

    public Long getRecipientId() {
        return recipientId;
    }

    public double getAmount() {
        return amount;
    }

    public double getIncentive() {
        return incentive;
    }
}