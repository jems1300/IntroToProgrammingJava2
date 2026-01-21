// balance: double
// pin: String
// + BankAccount(balance: double, pin: String)
// + getBalance(): String
// + getPin(): String
// + deposit(amount: double): void
// + withdraw(amount: double): void
//The next class contains two fields, the balance and the pin
public class BankAccount {
    private double balance;
    private String pin;

    public BankAccount(double newBalance, String newPin) {
        balance = newBalance;
        pin = newPin;
    }

    //Getters - methods that retrieve the value of a private variable. There aren't any Setters
    //but they update the value of a private variable

    public String getBalance() {
        return String.format("%,.2f", balance);
    }

    public String getPin() {
        return pin;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }
}   //Not sure what these are but they modify the balance
