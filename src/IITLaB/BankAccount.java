package IITLaB;
public class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private String gender;
    private double balance;
    private double limit;

    public BankAccount(String accountNumber, String accountHolder, String gender, double initialDeposit) {

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.gender = gender;

        if (initialDeposit < 100.0) {

            this.balance = 0.0;
            System.out.println("Warning: Minimum opening deposit is $100.0. Starting balance set to $0.0");
        }

        else {
            this.balance = initialDeposit;
        }

        this.limit = gender.equals("Female") ? 5000 : 4500;

    }

    public void deposit(double amount) {

        if (amount > 0 && amount <= 20000) {
            balance += amount;
            System.out.println("Deposited $" + amount);
        }
        else {
            System.out.println("Error: Deposit must be > $0 and <= $20000");
        }

    }

    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Error: Invalid amount");
        }

        else if (amount > limit) {
            System.out.println("Error: Transaction limit exceeded");
        }

        else if (amount > balance) {
            System.out.println("Error: Insufficient funds");
        }

        else {
            balance -= amount;
            System.out.println("Withdrew $" + amount);
        }

    }

    public void transferFund(BankAccount receiver, double amount) {
        if (amount <= 0) {
            System.out.println("Transfer declined: Invalid amount");
        }
        else if (amount > limit) {
            System.out.println("Transfer declined: Limit exceeded");
        }

        else if (amount > balance) {
            System.out.println("Transfer declined: Insufficient funds");
        }

        else {
            balance -= amount;
            receiver.balance += amount;
            System.out.println("Transferred $" + amount + " to " + receiver.accountHolder);
        }
    }

    public double getBalance() {
        return balance;
    }

    public String getSummary() {
        return "Account Number: " + accountNumber +
                "\nHolder: " + accountHolder +
                "\nGender: " + gender +
                "\nBalance: $" + balance +
                "\nLimit: " + limit;
    }
}