package com.example.demo;

import java.util.ArrayList;
import java.util.List;

public class Account {
    private static final double MIN_SAVINGS_VALUE = 500.00;
    private final String accountNumber;
    private final String holderName;
    private double balance;
    private final String accountType;
    private final List<String> accountHistory = new ArrayList<>();

    public Account(String accountNumber, String holderName, String accountType) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.accountType = accountType;
        balance = 0.0;
        accountHistory.add("Opened " + accountType + " account with balance: 0.00");
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        if ("SAVINGS".equals(accountType) && amount < MIN_SAVINGS_VALUE) {
            return false;
        }
        balance += amount;
        accountHistory.add("Deposit: +" + printAmount(amount) + " | Balance: " + printAmount(balance));
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        double nextBalance = balance - amount;
        if ("SAVINGS".equals(accountType) && nextBalance < MIN_SAVINGS_VALUE) {
            return false;
        }
        balance = nextBalance;
        accountHistory.add("Withdraw: -" + printAmount(amount) + " | Balance: " + printAmount(balance));
        return true;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public List<String> getAccountHistory() {
        return List.copyOf(accountHistory);
    }

    public String printAmount(double amount) {
        return String.format("%.2f", amount);
    }
}
