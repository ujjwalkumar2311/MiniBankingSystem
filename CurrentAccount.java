public class CurrentAccount extends BankAccount implements ITransaction {

    private double overdraftLimit;

    public CurrentAccount(int accNo, String name, double balance, double overdraftLimit) {
        super(accNo, name, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) throws Exception {
        if (amount > balance + overdraftLimit)
            throw new Exception("Overdraft limit exceeded");
        balance -= amount;
    }

    @Override
    public double calculateInterest() {
        return 0;
    }

    @Override
    public void transferFunds(BankAccount toAccount, double amount) {
        try {
            withdraw(amount);
            toAccount.deposit(amount);
            printTransactionReceipt("Transferred " + amount);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void printTransactionReceipt(String message) {
        System.out.println("[Current Receipt] " + message);
    }
}
