class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds! Available: " + balance);
        }
        balance -= amount;
    }
}

public class MainB {

    public static void main(String[] args) {

        BankAccount account = new BankAccount(5000);

        try {

            account.withdraw(3000);

            account.withdraw(2500);

        } catch (InsufficientFundsException e) {

            System.out.println(e.getMessage());

        }

    }
}
