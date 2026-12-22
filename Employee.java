
import java.util.Scanner;
class Employee {
    String name;
    int experience, performance, leadership, target;
    Employee(String name, int experience, int performance,
             int leadership, int target) {
        this.name = name;
        this.experience = experience;
        this.performance = performance;
        this.leadership = leadership;
        this.target = target;
    }
    void display() {
        System.out.println("\nEmployee Name: " + name);
        System.out.println("Experience: " + experience);
        System.out.println("Performance: " + performance);
        System.out.println("Leadership: " + leadership);
        System.out.println("Target: " + target + "%");
    }
    void promotion() {
        System.out.println("Promotion details not available.");
    }
}
class Manager extends Employee {
    Manager(String name, int experience, int performance,
            int leadership, int target) {
        super(name, experience, performance, leadership, target);
    }
    @Override
    void promotion() {
        int count = 0;
        if (experience >= 5) count++;
        if (performance >= 8) count++;
        if (leadership >= 8) count++;
        if (target >= 80) count++;
        System.out.println("\n===== MANAGER PROMOTION =====")
        if (count >= 3) {
            System.out.println("Promotion: APPROVED");
            System.out.println("New Designation: Senior Manager");
        } else {
            System.out.println("Promotion: NOT APPROVED");
            if (experience < 5)
                System.out.println("Experience needs improvement.");
            if (performance < 8)
                System.out.println("Performance needs improvement.");
            if (leadership < 8)
                System.out.println("Leadership needs improvement.");
            if (target < 80)
                System.out.println("Target achievement is low.");
        }
    }
}
class Developer extends Employee {
    Developer(String name, int experience, int performance,
              int leadership, int target) {
        super(name, experience, performance, leadership, target);
    }
    @Override
    void promotion() {
        int count = 0;
        if (experience >= 3) count++;
        if (performance >= 8) count++;
        if (leadership >= 6) count++;
        if (target >= 80) count++;
        System.out.println("\n===== DEVELOPER PROMOTION =====");
        if (count >= 3) {
            System.out.println("Promotion: APPROVED");
            System.out.println("New Designation: Senior Developer");
        } else {
            System.out.println("Promotion: NOT APPROVED");
            if (experience < 3)
                System.out.println("Experience needs improvement.");
            if (performance < 8)
                System.out.println("Performance needs improvement.");
            if (leadership < 6)
                System.out.println("Leadership needs improvement.");
            if (target < 80)
                System.out.println("Target achievement is low.");
        }
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== EMPLOYEE PROMOTION SYSTEM =====");
        System.out.println("1. Manager");
        System.out.println("2. Developer");
        System.out.print("Select Employee Type: ");
        int choice = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Experience: ");
        int experience = sc.nextInt();
        System.out.print("Enter Performance (1-10): ");
        int performance = sc.nextInt();
        System.out.print("Enter Leadership (1-10): ");
        int leadership = sc.nextInt();
        System.out.print("Enter Target Achievement (%): ");
        int target = sc.nextInt();
        Employee emp = null;
        if (choice == 1) {
            emp = new Manager(name, experience,
                    performance, leadership, target);
        } else if (choice == 2) {
            emp = new Developer(name, experience,
                    performance, leadership, target);
        } else {
            System.out.println("Invalid Choice!");
            sc.close();
            return;
        }
        emp.display();
        emp.promotion();
        sc.close();
    }
}