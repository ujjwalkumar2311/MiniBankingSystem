public abstract class BankAccount {

    private int accountNumber;
    private String accountHolderName;
    protected double balance;

    public static int totalAccountsCreated = 0;

    public BankAccount(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        totalAccountsCreated++;
    }

    // Encapsulation (getters/setters) used here
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    // Overloaded Deposit
    public void deposit(double amount) throws Exception {
        if (amount <= 0)
            throw new Exception("Invalid deposit amount");
        balance += amount;
    }

    public void deposit(double amount, String note) throws Exception {
        deposit(amount);
        System.out.println("Note: " + note);
    }

    public void withdraw(double amount) throws Exception {
        if (amount > balance)
            throw new Exception("Insufficient balance");
        balance -= amount;
    }

    public void getAccountDetails() {
        System.out.println("Account No: " + accountNumber);
        System.out.println("Name: " + accountHolderName);
        System.out.println("Balance: " + balance);
    }

    public abstract double calculateInterest();

    //There is no  Destructor  so, finalize() used here for garbage collection
    protected void finalize() {
        System.out.println("Account object destroyed");
    }
}
