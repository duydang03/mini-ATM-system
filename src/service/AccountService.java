package service;

import model.Account;
import model.Customer;
import util.InputUtil;
import util.ValidationUtil;

import java.text.NumberFormat;

public class AccountService {
    private Account account;
    private Customer customer;
    private boolean isAccountCreated() {
        if (account == null) {
            System.out.println("Please create an account first!");
            return false;
        }
        return true;
    }

    public void createAccount() {
        if (account != null) {
            System.out.print("An account already exists. Create a new one? (Y/N): ");
            String choice = InputUtil.readString();
            if (!choice.equalsIgnoreCase("Y")) {
                System.out.println("Account creation cancelled.");
                return;
            }
        }

        String accountNumber;
        do {
            System.out.print("Enter account number: ");
            accountNumber = InputUtil.readString();
            if (!ValidationUtil.isValidAccountNumber(accountNumber)) {
                System.out.println("Invalid account number (digits only, min 6).");
            }
        } while (!ValidationUtil.isValidAccountNumber(accountNumber));

        String name;
        do {
            System.out.print("Enter your name: ");
            name = InputUtil.readString();
            if (!ValidationUtil.isValidName(name)) {
                System.out.println("Name cannot be empty!");
            }
        } while (!ValidationUtil.isValidName(name));

        account = new Account(accountNumber, name, 0.0);
        customer = new Customer(name, account);

        System.out.println("\nAccount Created Successfully!");
        System.out.println("Account Number: " + account.getAccountnumber());
        System.out.println("Account Holder: " + customer.getName());
    }

    public void deposit() {
        if (!isAccountCreated()) return;

        double amount;
        do {
            System.out.print("Enter amount: ");
            amount = InputUtil.readDouble();

            if (!ValidationUtil.isValidAmount(amount)) {
                System.out.println("Amount must be greater than zero!");
            }
        } while (!ValidationUtil.isValidAmount(amount));

        account.setBalance(account.getBalance() + amount);
        System.out.println("Deposit Complete! Please check your account balance before leaving!");
    }

    public void withdraw() {
        if (!isAccountCreated()) return;

        double amount;
        do {
            System.out.print("Enter amount: ");
            amount = InputUtil.readDouble();

            if (!ValidationUtil.isValidAmount(amount)) {
                System.out.println("Amount must be greater than zero!");
            } else if (amount > account.getBalance()) {
                System.out.println("Insufficient balance!");
            }
        } while (!ValidationUtil.isValidAmount(amount) || amount > account.getBalance());

        account.setBalance(account.getBalance() - amount);
        System.out.println("Withdraw successful!");
        System.out.println("Please take your card first, then take money from the receiving area below!");
    }

    public void showBalance() {
        if (!isAccountCreated()) return;

        NumberFormat formatter = NumberFormat.getInstance();
        System.out.println("Balance: " + formatter.format(account.getBalance()) + " VND");
    }
}
