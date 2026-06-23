
public class SavingsAccount extends BankAccount implements ITransaction {

    private double interestRate;

    public SavingsAccount(int accNo, String name, double balance, double interestRate) {
        super(accNo, name, balance);
        this.interestRate = interestRate;
    }

    @Override
    public double calculateInterest() {
        return balance * interestRate / 100;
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
        System.out.println("[Savings Receipt] " + message);
    }
}
