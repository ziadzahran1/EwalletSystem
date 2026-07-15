package Model;

import java.util.ArrayList;
import java.util.List;

public class EwalletSystem {

    private static final String name = "EraaSoft EWalletSystem";

    private List<Account> accounts = new ArrayList<>();

    public String getName() {

        return name;
    }

    public List<Account> getAccounts() {

        return accounts;
    }

    public void setAccounts(List<Account> accounts) {

        this.accounts = accounts;
    }
}
