package exceptions;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== Part (a): mystery() ===");
        System.out.println(ExceptionDemo.mystery());

        System.out.println("\n=== Part (b): risky(0) ===");
        System.out.println(ExceptionDemo.risky(0));

        System.out.println("\n=== Part (b): risky(2) ===");
        System.out.println(ExceptionDemo.risky(2));

        System.out.println("\n=== Part (c): InsufficientFundsException ===");
        PaymentAccount account = new PaymentAccount(1000);
        try {
            account.withdraw(500);
            System.out.println("Withdrew 500, balance now: " + account.getBalance());
            account.withdraw(1000); // should fail: only 500 left
        } catch (InsufficientFundsException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("\n=== Part (d): try-with-resources ===");
        FileReaderDemo.readFirstLine("data.txt"); // file does not exist -> handled gracefully
    }
}