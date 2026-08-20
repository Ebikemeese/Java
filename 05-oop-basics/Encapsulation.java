/**
 * W3Schools Java Tutorial: Java Encapsulation
 * The meaning of Encapsulation is to make sure that "sensitive" data is hidden from users.
 * To achieve this, you must:
 * 1. Declare class variables/attributes as private.
 * 2. Provide public get and set methods to access and update the value of a private variable.
 */
class Account {
    // Private variables (data hiding)
    private String name;
    private double balance;

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String newName) {
        this.name = newName;
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }

    // Setter with validation logic
    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("Deposited: $" + amount + " | New Balance: $" + this.balance);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        Account myAcc = new Account();

        // myAcc.name = "John"; // Error: name has private access in Account

        // Using Setter
        myAcc.setName("John Doe");

        // Using Getter
        System.out.println("Account Holder: " + myAcc.getName());

        // Deposit money with encapsulated validation
        myAcc.deposit(500.0);
        myAcc.deposit(-50.0); // Will be rejected by setter validation

        System.out.println("Final Balance: $" + myAcc.getBalance());
    }
}
