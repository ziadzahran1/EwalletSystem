package service;

import Model.Account;

public interface AccountService {
    boolean createAccount(Account account);

    boolean getAccountByUserNameAndPassword(Account account);
}
