
import java.util.Scanner;

class Customer {

    String customerName;
    int previousUnit;
    int currentUnit;
    Customer(String customerName, int previousUnit, int currentUnit) {
        this.customerName = customerName;
        this.previousUnit = previousUnit;
        this.currentUnit = currentUnit;
    }

    int calculateUnits() {
        return currentUnit - previousUnit;
    }

    int calculateBill(int rate) {
        return calculateUnits() * rate;
    }

    void displayDetails(int rate) {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Previous Reading: " + previousUnit);
        System.out.println("Current Reading: " + currentUnit);
        System.out.println("Units Consumed: " + calculateUnits());
        System.out.println("Bill Amount: Rs." + calculateBill(rate));
    }
}

public class CurrentBill {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Per Unit Amount: ");
        int rate = sc.nextInt();

        System.out.print("Enter Number of Customers: ");
        int n = sc.nextInt();

        Customer[] customers = new Customer[n];
        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter Customer Details");

            System.out.print("Customer Name: ");
            String name = sc.next();

            System.out.print("Previous Reading: ");
            int previous = sc.nextInt();

            System.out.print("Current Reading: ");
            int current = sc.nextInt();

            customers[i] = new Customer(name, previous, current);
        }

        // Display all bills
        System.out.println("\n--- Electricity Bill Report ---");

        for (int i = 0; i < n; i++) {
            customers[i].displayDetails(rate);
            System.out.println();
        }
        int high = 0;
        int low = 0;

        for (int i = 1; i < n; i++) {

            if (customers[i].calculateUnits() >
                customers[high].calculateUnits()) {
                high = i;
            }

            if (customers[i].calculateUnits() <
                customers[low].calculateUnits()) {
                low = i;
            }
        }

        System.out.println("--- Highest Bill Customer ---");
        customers[high].displayDetails(rate);

        System.out.println("\n--- Lowest Bill Customer ---");
        customers[low].displayDetails(rate);

        sc.close();
    }
}
