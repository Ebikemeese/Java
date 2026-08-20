/**
 * W3Schools Java Tutorial: Java Custom Exceptions
 * Java allows you to create your own exception classes by extending Exception (checked) or RuntimeException (unchecked).
 */

// Custom Checked Exception
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

// Custom Unchecked Exception
class InsufficientFundsException extends RuntimeException {
    private double shortfall;

    public InsufficientFundsException(String message, double shortfall) {
        super(message);
        this.shortfall = shortfall;
    }

    public double getShortfall() {
        return shortfall;
    }
}

public class CustomExceptions {
    static void validateVoter(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Voter must be at least 18 years old. Provided: " + age);
        }
        System.out.println("Voter age verified: " + age);
    }

    static void withdraw(double balance, double amount) {
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds for withdrawal.", amount - balance);
        }
        System.out.println("Withdrawal successful. Remaining balance: $" + (balance - amount));
    }

    public static void main(String[] args) {
        // 1. Handling custom checked exception
        try {
            validateVoter(16);
        } catch (InvalidAgeException e) {
            System.out.println("Caught Custom Checked Exception: " + e.getMessage());
        }

        // 2. Handling custom unchecked exception
        try {
            withdraw(100.0, 150.0);
        } catch (InsufficientFundsException e) {
            System.out.println("Caught Custom Unchecked Exception: " + e.getMessage() + " (Shortfall: $" + e.getShortfall() + ")");
        }
    }
}
