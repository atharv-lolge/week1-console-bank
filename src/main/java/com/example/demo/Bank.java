package com.example.demo;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Bank {
    private final List<Account> accounts = new ArrayList<>();
    private Random random = new Random();
    public Account openAccount(String name){
        if (name == null || name.isBlank()) {
            return null;
        }
        return openAccount(name,"CURRENT");
    }

    public Account openAccount(String name ,String account_type){
        if(name==null||name.isBlank()){
            return null;
        }
        String type = "SAVINGS".equalsIgnoreCase(account_type)?"SAVINGS":"CURRENT";
        Account account = new Account(generateAccountNumber(),name,type);
        accounts.add(account);
        return account;
    }

    private String generateAccountNumber() {
        String number = String.valueOf(random.nextInt(100000, 1000000));
        while (findAccount(number) != null) {
            number = String.valueOf(random.nextInt(100000, 1000000));
        }
        return number;
    }

    public Account findAccount(String account_no) {
        if (account_no == null || account_no.isBlank()) {
            return null;
        }
        account_no = account_no.trim();
        if (!account_no.matches("[1-9]\\d{5}")) {
            return null;
        }
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(account_no)) {
                return account;
            }
        }
        return null;
    }

    public List<Account> listAccounts() {
        return List.copyOf(accounts);
    }


}
