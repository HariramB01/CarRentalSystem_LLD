import utils.Account;
import utils.User;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class AccountManager {

    private static volatile AccountManager accountManagerInstance;

    private UserManager userManager;

    private final Map<String, Account> accounts;

    private final AtomicInteger idCounter = new AtomicInteger(0);

    private AccountManager() {
        this.accounts = new ConcurrentHashMap<>();
    }

    public static AccountManager getAccountManagerInstance() {
        if (accountManagerInstance == null) {
            synchronized (AccountManager.class) {
                if (accountManagerInstance == null) {
                    accountManagerInstance = new AccountManager();
                }
            }
        }
        return accountManagerInstance;
    }

    public String addAccount(String userId, Account account) {
        Optional<User> user = userManager.findUserByUserId(userId);
        boolean accountExists = accounts.containsKey(account.getAccountNumber());
        if (user.isPresent() && !accountExists) {
            accounts.put(account.getAccountNumber(), account);
            return "Account added successfully";
        }
        if (user.isEmpty()) {
            return "user not available";
        }
        return "account already exists";
    }

    public List<Account> getAccounts() {
        return accounts.entrySet().stream()
                .map(Map.Entry::getValue)
                .toList();
    }

    public String removeAccount(String userId, String accountNumber) {
        Optional<User> user = userManager.findUserByUserId(userId);
        boolean accountExists = accounts.containsKey(accountNumber);
        if (user.isPresent() && !accountExists) {
            accounts.remove(accountNumber);
            return "Account removed successfully";
        }
        if (user.isEmpty()) {
            return "user not available";
        }
        return "account not exists";
    }

    public String findAccountByAccountNumber(String userId, String accountNumber) {
        Optional<User> user = userManager.findUserByUserId(userId);
        boolean accountExists = accounts.containsKey(accountNumber);
        if (user.isPresent() && !accountExists) {
            return accounts.get(accountNumber).toString();
        }
        if (user.isEmpty()) {
            return "user not available";
        }
        return "account not exists";
    }
}
