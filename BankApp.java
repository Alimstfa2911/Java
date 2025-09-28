class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited :" + amount);
        } else {
            System.out.println("Insufficient balance or invalid");
        }
    }

    public void withdraw(double amount) {
        if(amount > 0 && amount <= balance ) {
            balance -= amount;
            System.out.println("Withdraw: " + amount);
        } else {
            System.out.println("Insufficient balance ");
        }
    }

    public void chackBalance() {
        System.out.println("Account Balance : " + balance);
    }

}

public class BankApp {
    public static void main(String args[]) {
        BankAccount account = new BankAccount("ACC01", 5000);
        account.chackBalance();
        account.deposit(2000);
        account.withdraw(1000);
        account.chackBalance();

    }
}