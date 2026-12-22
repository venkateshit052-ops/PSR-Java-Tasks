class Account {
    String customerName;
    int depositAmount;
    int interestRate;
     
    static int years=5;
    Account(String customerName, int depositAmount, int interestRate) {
        this.customerName = customerName;
        this.depositAmount = depositAmount;
        this.interestRate = interestRate;
    }
    int calculateInterest() {
        return (depositAmount * interestRate * years) / 100;
    }
    void displayDetails() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Deposit Amount: " + depositAmount);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Interest Amount Credited:" + calculateInterest());
        System.out.println();
    }
}
public class Interest {
    public static void main(String[] args) {
        Account account1 = new Account("Senthil", 10000, 5);
        Account account2 = new Account("Kumar", 20000, 6);
        Account account3 = new Account("Arun", 15000, 7);
        Account account4 = new Account("Ajith", 30000, 8);
        Account[] customers={
            account1, account2, account3, account4
        };
        System.out.println("--- Interest Report ---");
        for (Account customer : customers) {
            customer.displayDetails();
        }
    }
}