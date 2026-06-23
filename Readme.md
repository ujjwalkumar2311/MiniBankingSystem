 /*Mini Banking System */

## Place where Encapsulation is Used

Encapsulation is used in the `BankAccount` class by declaring all data members as private and giving access through public methods.

Example:

private int accountNumber;
private String accountHolderName;
private double balance;

These private variables are accessed using getter methods:

public int getAccountNumber() { return accountNumber; }
public String getAccountHolderName() { return accountHolderName; }
public double getBalance() { return balance; }
This ensures that:

Direct access to data is not allowed
Data is protected from misuse
Validation can be applied before changing values
Internal implementation is hidden


# Place where Polymorphism is Used

Polymorphism is used by method overriding and runtime method dispatch.

Example:
BankAccount acc = new SavingsAccount(...);
The method:
public double calculateInterest()
is:
Declared in BankAccount (abstract class)
Overridden in SavingsAccount
Overridden differently in CurrentAccount

When  we call  calculateInterest() , the method of the actual object type (SavingsAccount or CurrentAccount) is executed at runtime.
This shows  runtime polymorphism.


# Why Abstraction is needed:

we can  implement  Abstraction by using  abstract class:

public abstract class BankAccount
and an abstract method:
public abstract double calculateInterest();

It  is required because:
It hides unnecessary internal details
It provides a common structure for all account types
and  child classes can implement their own logic



