package service;

import Model.Account;
import Model.EwalletSystem;

import java.util.List;
import java.util.Optional;

public class AccountServiceImpl implements AccountService {

    private EwalletSystem eWalletSystem = new EwalletSystem();


    @Override
    public Account createAccount(Account account) {

        List<Account> accounts = eWalletSystem.getAccounts();


        Optional<Account> optionalAccount = accounts.stream()
                .filter(acc -> acc.getUserName().equals(account.getUserName()))
                .findAny();


        if (optionalAccount.isPresent()) {
            return null;
        }


        eWalletSystem.getAccounts().add(account);
        return account;
    }


    @Override
    public Account getAccountByUserNameAndPassword(Account account) {

        List<Account> accounts = eWalletSystem.getAccounts();


        Optional<Account> optionalAccount = accounts.stream()
                .filter(acc -> acc.getUserName().equals(account.getUserName()))
                .findAny();


        if (optionalAccount.isPresent()) {
            return optionalAccount.get();
        }

        return null;
    }

    @Override
    public Account deposit(Account account, double amount) {
        List<Account> accounts = eWalletSystem.getAccounts();

        Optional<Account> optionalAccount = accounts.stream()
                .filter(acc -> acc.getUserName().equals(account.getUserName()) &&
                        acc.getPassword().equals(account.getPassword()))
                .findAny();

        if (optionalAccount.isEmpty()) {
            return null;
        }

        if (amount < 100) {
            return null;
        }

        Account accountDeposit = optionalAccount.get();
        accountDeposit.setBalance(accountDeposit.getBalance() + amount);
        return accountDeposit;
    }

    @Override
    public Account withdraw(Account account, double amount) {
        List<Account> accounts = eWalletSystem.getAccounts();

        Optional<Account> optionalAccount = accounts.stream()
                .filter(acc -> acc.getUserName().equals(account.getUserName()) &&
                        acc.getPassword().equals(account.getPassword()))
                .findAny();

        if (optionalAccount.isEmpty()) {
            return null;
        }

        if (amount < 100) {
            return null;
        }

        Account accountWithdraw = optionalAccount.get();
        if (accountWithdraw.getBalance() < amount) {
            return null;
        }
        accountWithdraw.setBalance(accountWithdraw.getBalance() - amount);
        return accountWithdraw;
    }
}