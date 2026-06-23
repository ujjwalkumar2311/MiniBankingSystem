public interface ITransaction {
    void transferFunds(BankAccount toAccount, double amount);
    void printTransactionReceipt(String message);
}
