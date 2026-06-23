import java.util.*;

public class Main {

    static List<BankAccount> accounts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n1.Create Account\n2.Deposit\n3.Withdraw\n4.Transfer\n5.View Accounts\n6.Exit");
            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1 -> createAccount();
                    case 2 -> deposit();
                    case 3 -> withdraw();
                    case 4 -> transfer();
                    case 5 -> viewAccounts();
                    case 6 -> System.exit(0);
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    static BankAccount findAccount(int accNo) {
        for (BankAccount acc : accounts)
            if (acc.getAccountNumber() == accNo){
                return acc;
            }
                
        return null;
    }

    static void createAccount() {
        System.out.println("1.Savings  2.Current");
        int type = sc.nextInt();

        System.out.print("Acc No: ");
        int accNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Balance: ");
        double bal = sc.nextDouble();

        if (type == 1) {
            System.out.print("Interest Rate: ");
            double rate = sc.nextDouble();
            accounts.add(new SavingsAccount(accNo, name, bal, rate));
        } else {
            System.out.print("Overdraft Limit: ");
            double limit = sc.nextDouble();
            accounts.add(new CurrentAccount(accNo, name, bal, limit));
        }
    }

    static void deposit() throws Exception {
        System.out.print("Acc No: ");
        int accNo = sc.nextInt();
        BankAccount acc = findAccount(accNo);
        if (acc == null) throw new Exception("Invalid Account");

        System.out.print("Amount: ");
        double amt = sc.nextDouble();
        acc.deposit(amt);
    }

    static void withdraw() throws Exception {
        System.out.print("Acc No: ");
        int accNo = sc.nextInt();
        BankAccount acc = findAccount(accNo);
        if (acc == null) throw new Exception("Invalid Account");

        System.out.print("Amount: ");
        double amt = sc.nextDouble();
        acc.withdraw(amt);
    }

    static void transfer() {
        System.out.print("From Acc: ");
        int from = sc.nextInt();
        System.out.print("To Acc: ");
        int to = sc.nextInt();
        System.out.print("Amount: ");
        double amt = sc.nextDouble();

        BankAccount fromAcc = findAccount(from);
        BankAccount toAcc = findAccount(to);

        if (fromAcc instanceof ITransaction tx) {
            tx.transferFunds(toAcc, amt);
        }
    }

    static void viewAccounts() {
        for (BankAccount acc : accounts) {
            acc.getAccountDetails();
            System.out.println("Interest: " + acc.calculateInterest());
            System.out.println("----------------");
        }
    }
}
