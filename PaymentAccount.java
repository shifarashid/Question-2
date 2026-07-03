package exceptions;

public class PaymentAccount {

    private double balance;

    public PaymentAccount(double openingBalance) {
        this.balance = openingBalance;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(
                "Cannot withdraw " + amount + ": balance is only " + balance);
        }
        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }
}