package com.example.demo;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static Double readAmount(Scanner scanner,String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                return Double.parseDouble(input);
            }catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    public static void main(String[] args) {
        Bank bank = new Bank();
        try(Scanner sc = new Scanner(System.in)) {
            boolean running = true;
            while(running) {
                System.out.println("\n1) Open account  \n2) Deposit  \n3) Withdraw  \n4) List accounts  \n5) Exit\n");
                String choice = sc.nextLine().trim();
                switch (choice) {
                    case "1"-> {
                        System.out.print("Holder name: ");
                        String holderName = sc.nextLine().trim();
                        System.out.println("Account type (SAVINGS / CURRENT, default CURRENT): ");
                        String Type = sc.nextLine().trim();
                        Account created =Type.isEmpty() ? bank.openAccount(holderName) : bank.openAccount(holderName,Type);
                        System.out.println(created != null
                                ? "Opened " + created.getAccountNumber() + " (" + created.getAccountType() + ") for "
                                + created.getHolderName() + " | Balance: " + created.printAmount(created.getBalance())
                                : "Account creation failed: holder name cannot be blank.");

                        }
                    case "2"-> {
                        System.out.print("Account number: ");
                        String accountNumber = sc.nextLine().trim();
                        Account ac = bank.findAccount(accountNumber);
                        if (ac == null) {
                            System.out.println("Account number " + accountNumber + " not found.");
                            break;
                        }
                        double amount = readAmount(sc, "Deposit amount: ");
                        System.out.println(ac.deposit(amount)
                                ? "Deposited " + ac.printAmount(amount) + ". New balance: " + ac.printAmount(ac.getBalance())
                                : "Deposit rejected: amount must be greater than 0.00 (and at least 500.00 for SAVINGS).");

                    }

                    case "3" -> {
                        System.out.print("Account number: ");
                        Account acc = bank.findAccount(sc.nextLine());
                        if (acc == null) {
                            System.out.println("Account not found.");
                            break;
                        }
                        double amount = readAmount(sc, "Withdraw amount: ");
                        System.out.println(acc.withdraw(amount)
                                ? "Withdrew " + acc.printAmount(amount) + ". New balance: " + acc.printAmount(acc.getBalance())
                                : "Withdrawal rejected (check positive amount, balance "
                                + acc.printAmount(acc.getBalance()) + ", and 500.00 minimum for SAVINGS).");
                    }

                    case "4" -> {
                        List<Account> all = bank.listAccounts();
                        if (all.isEmpty()) {
                            System.out.println("No accounts opened yet.");
                            break;
                        }
                        for (Account acc : all) {
                            System.out.println(acc.getAccountNumber() + " | " + acc.getHolderName() + " | "
                                    + acc.getAccountType() + " | Balance: " + acc.printAmount(acc.getBalance()));
                            for (String entry : acc.getAccountHistory()) {
                                System.out.println("   - " + entry);
                            }
                        }
                    }
                    case "5" -> {
                        running = false;
                    }

                    default -> System.out.println("Please choose an option from 1 to 5.");

                }


                }

                }
            }
        }


