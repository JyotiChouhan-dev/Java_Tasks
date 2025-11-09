import java.util.*;

interface Account {
    void deposit(int amount);
    void withdraw(int amount);
    int getBalance();
    String getAccountType();
}

class TransactionLogger {
    public void log(String message) {
        System.out.println("[LOG] " + message);
    }
}

interface NotificationService {
    void notifyUser(String message);
}

class EmailNotification implements NotificationService {
    @Override
    public void notifyUser(String message) {
        System.out.println("[EMAIL SENT] " + message);
    }
}

class SMSNotification implements NotificationService {
    @Override
    public void notifyUser(String message) {
        System.out.println("[SMS SENT] " + message);
    }
}

class SavingsAccount implements Account {
    private int balance;
    private final TransactionLogger logger;
    private final NotificationService notifier;

    public SavingsAccount(TransactionLogger logger, NotificationService notifier) {
        this.balance = 0;
        this.logger = logger;
        this.notifier = notifier;
    }

    @Override
    public void deposit(int amount) {
        balance += amount;
        logger.log("Deposited " + amount + " to Savings Account");
        notifier.notifyUser("Your Savings Account credited with " + amount);
    }

    @Override
    public void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
            logger.log("Withdrawn " + amount + " from Savings Account");
            notifier.notifyUser("You withdrew " + amount + " from Savings Account");
        } else {
            logger.log("Insufficient funds in Savings Account!");
        }
    }

    @Override
    public int getBalance() {
        return balance;
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }
}

class CurrentAccount implements Account {
    private int balance;
    private final int overdraftLimit = 5000;
    private final TransactionLogger logger;
    private final NotificationService notifier;

    public CurrentAccount(TransactionLogger logger, NotificationService notifier) {
        this.balance = 0;
        this.logger = logger;
        this.notifier = notifier;
    }

    @Override
    public void deposit(int amount) {
        balance += amount;
        logger.log("Deposited " + amount + " to Current Account");
        notifier.notifyUser("Your Current Account credited with " + amount);
    }

    @Override
    public void withdraw(int amount) {
        if (balance + overdraftLimit >= amount) {
            balance -= amount;
            logger.log("Withdrawn " + amount + " from Current Account");
            notifier.notifyUser("You withdrew " + amount + " from Current Account");
        } else {
            logger.log("Overdraft limit reached in Current Account!");
        }
    }

    @Override
    public int getBalance() {
        return balance;
    }

    @Override
    public String getAccountType() {
        return "Current";
    }
}

interface InterestBearing {
    int calculateInterest(int balance);
}

class SavingsInterestCalculator implements InterestBearing {
    private final double interestRate = 0.03; 

    @Override
    public int calculateInterest(int balance) {
        return (int) (balance * interestRate);
    }
}

class BankService {
    private final TransactionLogger logger;

    public BankService(TransactionLogger logger) {
        this.logger = logger;
    }

    public void performMonthlyInterest(Account account, InterestBearing calculator) {
        int interest = calculator.calculateInterest(account.getBalance());
        account.deposit(interest);
        logger.log("Interest added to " + account.getAccountType() + ": " + interest);
    }
}

class AccountCreation {
    private final TransactionLogger logger;
    private final NotificationService notifier;

    public AccountCreation(TransactionLogger logger, NotificationService notifier) {
        this.logger = logger;
        this.notifier = notifier;
    }

    public Account createAccount(String accType) {
        switch (accType.toLowerCase()) {
            case "savings":
                return new SavingsAccount(logger, notifier);
            case "current":
                return new CurrentAccount(logger, notifier);
            default:
                throw new IllegalArgumentException("Invalid account type!");
        }
    }
}

public class BankAppDemo {
    public static void main(String[] args) {
        TransactionLogger logger = new TransactionLogger();
        NotificationService notifier = new EmailNotification(); 

        AccountCreation create = new AccountCreation(logger, notifier);
        Account savings = create.createAccount("savings");
        Account current = create.createAccount("current");

        savings.deposit(10000);
        current.deposit(5000);
        current.withdraw(8000);

        InterestBearing interestCalc = new SavingsInterestCalculator();
        BankService service = new BankService(logger);
        service.performMonthlyInterest(savings, interestCalc);

        System.out.println("\n----------------------------");
        System.out.println("Savings Balance: " + savings.getBalance());
        System.out.println("Current Balance: " + current.getBalance());
    }
}
