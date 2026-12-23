import java.util.Scanner;
abstract class Employee {
private String name;
private String employeeId;
private double basicSalary;
public Employee(String name, String employeeId, double basicSalary) {
if (name.isEmpty() || employeeId.isEmpty()) {
throw new IllegalArgumentException("Name and ID cannot be empty");
}
if (basicSalary < 10000 || basicSalary > 500000) {
throw new IllegalArgumentException("Invalid basic salary");
}
this.name = name;
this.employeeId = employeeId;
this.basicSalary = basicSalary;
}
public String getName() {
return name;
}
public String getEmployeeId() {
return employeeId;
}
public double getBasicSalary() {
return basicSalary;
}
public abstract double calculateSalary();
public abstract void displayDetails();
}
class Developer extends Employee {
private double technicalAllowance;
public Developer(String name, String id, double salary,
double technicalAllowance) {
super(name, id, salary);
if (technicalAllowance < 0) {
throw new IllegalArgumentException("Invalid allowance");
}
this.technicalAllowance = technicalAllowance;
}
public double getTechnicalAllowance() {
return technicalAllowance;
}
@Override
public double calculateSalary() {
return getBasicSalary() + technicalAllowance;
}
@Override
public void displayDetails() {
System.out.println("Employee Name: " + getName());
System.out.println("Employee ID: " + getEmployeeId());
System.out.println("Role: Developer");
System.out.printf("Basic Salary: %.0f%n", getBasicSalary());
System.out.printf("Technical Allowance: %.0f%n",
technicalAllowance);
System.out.printf("Total Salary: %.0f%n", calculateSalary());
}
}
class JavaDeveloper extends Developer {
private String skillLevel;
private double javaBonus;
public JavaDeveloper(String name, String id, double salary,
double allowance, String skillLevel,
double javaBonus) {
super(name, id, salary, allowance);
if (javaBonus < 0 || javaBonus > 50000) {
throw new IllegalArgumentException("Invalid bonus");
}
this.skillLevel = skillLevel;
this.javaBonus = javaBonus;
}
@Override
public double calculateSalary() {
return super.calculateSalary() + javaBonus;
}
@Override
public void displayDetails() {
System.out.println("Employee Name: " + getName());
System.out.println("Employee ID: " + getEmployeeId());
System.out.println("Role: Java Developer");
System.out.printf("Basic Salary: %.0f%n", getBasicSalary());
System.out.printf("Technical Allowance: %.0f%n",
getTechnicalAllowance());
System.out.println("Skill Level: " + skillLevel);
System.out.printf("Java Bonus: %.0f%n", javaBonus);
System.out.printf("Total Salary: %.0f%n", calculateSalary());
}
}
class PythonDeveloper extends Developer {
private double pythonBonus;
public PythonDeveloper(String name, String id, double salary,
double allowance, double pythonBonus) {
super(name, id, salary, allowance);
if (pythonBonus < 0 || pythonBonus > 50000) {
throw new IllegalArgumentException("Invalid bonus");
}
this.pythonBonus = pythonBonus;
}
@Override
public double calculateSalary() {
return super.calculateSalary() + pythonBonus;
}
@Override
public void displayDetails() {
System.out.println("Employee Name: " + getName());
System.out.println("Employee ID: " + getEmployeeId());
System.out.println("Role: Python Developer");
System.out.printf("Basic Salary: %.0f%n", getBasicSalary());
System.out.printf("Technical Allowance: %.0f%n",
getTechnicalAllowance());
System.out.printf("Python Bonus: %.0f%n", pythonBonus);
System.out.printf("Total Salary: %.0f%n", calculateSalary());
}
}
class Manager extends Employee {
private double managementAllowance;
public Manager(String name, String id, double salary,
double managementAllowance) {
super(name, id, salary);
if (managementAllowance < 0) {
throw new IllegalArgumentException("Invalid allowance");
}
this.managementAllowance = managementAllowance;
}
@Override
public double calculateSalary() {
return getBasicSalary() + managementAllowance;
}
@Override
public void displayDetails() {
System.out.println("Employee Name: " + getName());
System.out.println("Employee ID: " + getEmployeeId());
System.out.println("Role: Manager");
System.out.printf("Basic Salary: %.0f%n", getBasicSalary());
System.out.printf("Management Allowance: %.0f%n",
managementAllowance);
System.out.printf("Total Salary: %.0f%n", calculateSalary());
}
}
public class EmployeeSalary {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
String role = sc.nextLine();
String name = sc.nextLine();
String id = sc.nextLine();
double salary = Double.parseDouble(sc.nextLine());
Employee emp;
switch (role.toLowerCase()) {
case "developer": {
double allowance = Double.parseDouble(sc.nextLine());
emp = new Developer(name, id, salary, allowance);
break;
}
case "javadeveloper": {
double allowance = Double.parseDouble(sc.nextLine());
String skill = sc.nextLine();
double bonus = Double.parseDouble(sc.nextLine());
emp = new JavaDeveloper(
name, id, salary, allowance, skill, bonus
);
break;
}
case "pythondeveloper": {
double allowance = Double.parseDouble(sc.nextLine());
double bonus = Double.parseDouble(sc.nextLine());
emp = new PythonDeveloper(
name, id, salary, allowance, bonus
);
break;
}
case "manager": {
double allowance = Double.parseDouble(sc.nextLine());
emp = new Manager(name, id, salary, allowance);
break;
}
default:
System.out.println("Invalid Employee Role");
sc.close();
return;
}
emp.displayDetails();
sc.close();
}
}