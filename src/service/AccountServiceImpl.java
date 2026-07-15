package service;

import Model.Account;
import Model.EwalletSystem;

import java.util.List;
import java.util.Optional;

public class AccountServiceImpl implements AccountService {

    private EwalletSystem ewalletSystem = new EwalletSystem();

    @Override
    public boolean createAccount(Account account) {
        List<Account> accounts = ewalletSystem.getAccounts();

        Optional<Account> optionalAccount = accounts.stream()
                .filter(acc -> acc.getUserName().equals(account.getUserName())
                        || acc.getPhoneNumber().equals(account.getPhoneNumber()))
                .findAny();

        if (optionalAccount.isPresent()) {
            return false;
        }

        ewalletSystem.getAccounts().add(account);
        return true;
    }


    @Override
    public boolean getAccountByUserNameAndPassword(Account account) {
        List<Account> accounts = ewalletSystem.getAccounts();

        Optional<Account> optionalAccount = accounts.stream()
                .filter(acc -> acc.getUserName().equals(account.getUserName())
                        && acc.getPassword().equals(account.getPassword()))
                .findAny();


        return optionalAccount.isPresent();
    }
}