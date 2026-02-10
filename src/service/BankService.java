package service;

import util.InputUtil;

import java.awt.*;

public class BankService {
    private AccountService accountService = new AccountService();

    public void start() {
        int choice;
        do {
            showmenu();
            choice= InputUtil.readInt();
            handleChoice(choice);
        } while (choice!=0);
    }

    private void showmenu(){
        System.out.println("_______Please select the service below______");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. View Balance");
        System.out.println("0. Exit");
        System.out.println("____________________________________________");
    }

    private void handleChoice(int choice){
        switch (choice){
            case 1 -> accountService.createAccount();
            case 2 -> accountService.deposit();
            case 3 -> accountService.withdraw();
            case 4 -> accountService.showBalance();
            case 0 -> System.out.println("Thank you for using Mini ATM System!");
        }
    }
}
