public class Main {
    public static void main(String[] args) {
        BankAccount newBankAccount = new BankAccount(3000, "1234");

        newBankAccount.deposit(5000);
        newBankAccount.withdraw(1200);

        System.out.println(newBankAccount.getBalance());
        System.out.println(newBankAccount.getPin());
    }
}