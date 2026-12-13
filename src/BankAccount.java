

public class BankAccount {

    private double balance = 5000;

    public void deposit(double amount) {

        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit successful!");
        }
        else {
            System.out.println("Invalid amount!");
        }
    }

    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount!");
        }
        else if (amount > balance) {
            System.out.println("Insufficient balance!");
        }
        else {
            balance = balance - amount;
            System.out.println("Withdrawal successful!");
        }
    }

    public double getBalance() {
        return balance;
    }
}