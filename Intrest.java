package inheritence;
class BankAccount {
    protected String accountType;

    BankAccount(String accountType) {
        this.accountType = accountType;
    }

    double calculateInterest(double amount) {
        return 0;                       
    }

    String getAccountType() {
        return accountType;
    }
}

class SavingsAccount extends BankAccount {
    private static final double RATE = 4.0;

    SavingsAccount() {
        super("Savings Account");
    }

    @Override
    double calculateInterest(double amount) {
        return amount * RATE / 100;
    }
}

class CurrentAccount extends BankAccount {
    private static final double RATE = 2.0;

    CurrentAccount() {
        super("Current Account");
    }

    @Override
    double calculateInterest(double amount) {
        return amount * RATE / 100;
    }
}

class FixedDepositAccount extends BankAccount {
    private static final double RATE = 7.0;

    FixedDepositAccount() {
        super("Fixed Deposit");
    }

    double calculateInterest(double amount) {
        return amount * RATE / 100;
    }
}

public class Intrest {
    public static void main(String[] args) {
        double amount = 10000;
        BankAccount[] accounts = {
            new SavingsAccount(),
            new CurrentAccount(),
            new FixedDepositAccount()
        };

        for (BankAccount acc : accounts) {
            double interest = acc.calculateInterest(amount);
            System.out.println(acc.getAccountType() + " Interest: Rs." + (int) interest);
        }
    }
}