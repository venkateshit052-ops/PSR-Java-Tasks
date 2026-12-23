abstract class Bank {
    abstract void deposit(int amount);
    abstract void withdraw(int amount);
    abstract void getBalance();
}
class SBI extends Bank {
    int balance = 5000;
    void deposit(int amount) {
        balance = balance + amount;
        System.out.println("Amount Deposited:" + amount);
}
    void withdraw(int amount) {
        if (balance >= amount) {
            balance = balance - amount;
            System.out.println("Amount Withdrawn:" + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }
    void getBalance() {
    System.out.println("Current Balance: " + balance);
}
}
public class Account {
    public static void main(String[] args) {
        SBI obj = new SBI();
        obj.getBalance();
        obj.deposit(1000);
        obj.withdraw(2000);
        obj.getBalance();
    }
}
