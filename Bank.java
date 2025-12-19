import java.util.Scanner;

class Bank {
    private double balance;

    Bank(double balance) {
        this.balance = balance;
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Insufficient balance");
        }
    }

    void deposit(double amount) {
        balance += amount;
    }

    double getBalance() {
        return balance;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Bank b = new Bank(5000);
        b.withdraw(2000);
        b.deposit(1000);

        System.out.println("Final Balance: " + b.getBalance());

        sc.close();
    }
}
