package service;

import Model.Account;

import java.util.Scanner;

public class ApplicationServiceImpl implements ApplicationService {

    private AccountService accountService = new AccountServiceImpl();
    private Scanner scanner = new Scanner(System.in);

    @Override
    public void startApplication() {
        System.out.println("---------> hello sir :) <------- ");

        int invalidAttemptsCounter = 0;

        while (true) {
            System.out.println("1.login     2.signup     3.Exit");
            System.out.println("pls enter your choose.....");

            int choose = scanner.nextInt();

            boolean isExit = false;

            switch (choose) {
                case 1:
                    login();
                    break;
                case 2:
                    signup();
                    break;
                case 3:
                    System.out.println("have a nice day :)...");
                    isExit = true;
                    break;
                default:
                    System.out.println("invalid choose");
                    invalidAttemptsCounter++;
            }

            if (isExit) break;

            if (invalidAttemptsCounter == 4) {
                System.out.println("many times invalid choose pls contact with admin :(.....");
                break;
            }
        }
    }


    private void login() {

        System.out.println("pls enter username: ");
        String userName = scanner.next();

        System.out.println("pls enter password: ");
        String password = scanner.next();

        Account account = new Account(userName, password);

        boolean isAccountExist = accountService.getAccountByUserNameAndPassword(account);

        if (isAccountExist) {
            System.out.println("login success :) ...");
            showProfile();
        } else {
            System.out.println("invalid user name or password :( ...");
        }
    }

    private void signup() {

        System.out.println("pls enter username: ");
        String userName = scanner.next();

        System.out.println("pls enter password: ");
        String password = scanner.next();

        System.out.println("pls enter age: ");
        int age = scanner.nextInt();

        System.out.println("pls enter Phone Number: ");
        String phoneNumber = scanner.next();

        Account account = new Account(userName, password, age, phoneNumber);

        boolean isAccountCreated = accountService.createAccount(account);

        if (isAccountCreated) {
            System.out.println("account created success :) ...");
            showProfile();
        } else {
            System.out.println("user name already exist on system :( ...");
        }
    }


    private void showProfile() {
        while (true) {

            System.out.println("1.deposit   2.withdraw   3.show balance   4.logout");

            int choose = scanner.nextInt();

            switch (choose) {

                case 1:
                    System.out.println("deposit selected");
                    break;

                case 2:
                    System.out.println("withdraw selected");
                    break;

                case 3:
                    System.out.println("show balance selected");
                    break;

                case 4:
                    System.out.println("logout success :)");
                    return;

                default:
                    System.out.println("invalid choose");
            }

        }
    }
}