import java.util.Scanner;
class BankAccount {
private String name;
private String accountNumber;
private double balance;
public BankAccount(String name, String accountNumber, double balance) {
if (name.isEmpty() || accountNumber.isEmpty() || balance < 0) {
throw new IllegalArgumentException("Invalid account details");
}
this.name = name;
this.accountNumber = accountNumber;
this.balance = balance;
}
public String getName() {
return name;
}
public String getAccountNumber() {
return accountNumber;
}
public double getBalance() {
return balance;
}
public void debit(double amount) {
balance -= amount;
}
public void credit(double amount) {
balance += amount;
}
}
interface PaymentMethod {
boolean pay(BankAccount sender, BankAccount receiver,
double amount, String pin);
}
class UpiPayment implements PaymentMethod {
private String upiPin;
public UpiPayment(String upiPin) {
if (!upiPin.matches("\\d{4}")) {
throw new IllegalArgumentException("UPI PIN must have 4 digits");
}
this.upiPin = upiPin;
}
public boolean verifyPin(String pin) {
return upiPin.equals(pin);
}
@Override
public boolean pay(BankAccount sender, BankAccount receiver,
double amount, String pin) {
if (!verifyPin(pin)) {
System.out.println("UPI Transaction Failed");
System.out.println("Reason: Invalid UPI PIN");
return false;
}
if (amount <= 0) {
System.out.println("UPI Transaction Failed");
System.out.println("Reason: Invalid Amount");
return false;
}
if (sender.getBalance() < amount) {
System.out.println("UPI Transaction Failed");
System.out.println("Reason: Insufficient Balance");
return false;
}
sender.debit(amount);
receiver.credit(amount);
System.out.println("UPI Transaction Successful");
System.out.println();
System.out.println("Sender: " + sender.getName());
System.out.println("Receiver: " + receiver.getName());
System.out.println("Transferred Amount: " + amount);
System.out.println("Sender Balance: " + sender.getBalance());
System.out.println("Receiver Balance: " + receiver.getBalance());
return true;
}
}
class DebitCardPayment implements PaymentMethod {
private String cardPin;
public DebitCardPayment(String cardPin) {
if (!cardPin.matches("\\d{4}")) {
throw new IllegalArgumentException("Invalid card PIN");
}
this.cardPin = cardPin;
}
@Override
public boolean pay(BankAccount sender, BankAccount receiver,
double amount, String pin) {
if (!cardPin.equals(pin)) {
System.out.println("Debit Card Payment Failed");
System.out.println("Reason: Invalid Card PIN");
return false;
}
if (amount <= 0 || sender.getBalance() < amount) {
System.out.println("Debit Card Payment Failed");
System.out.println("Reason: Invalid amount or insufficient balance");
return false;
}
sender.debit(amount);
receiver.credit(amount);
System.out.println("Debit Card Payment Successful");
System.out.println("Sender: " + sender.getName());
System.out.println("Receiver: " + receiver.getName());
System.out.println("Transferred Amount: " + amount);
System.out.println("Sender Balance: " + sender.getBalance());
System.out.println("Receiver Balance: " + receiver.getBalance());
return true;
}
}
public class SmartBanking {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
String name1 = sc.nextLine();
String acc1 = sc.nextLine();
double balance1 = Double.parseDouble(sc.nextLine());
String pin1 = sc.nextLine();
String name2 = sc.nextLine();
String acc2 = sc.nextLine();
double balance2 = Double.parseDouble(sc.nextLine());
String pin2 = sc.nextLine();
BankAccount sender =
new BankAccount(name1, acc1, balance1);
BankAccount receiver =
new BankAccount(name2, acc2, balance2);
UpiPayment upi = new UpiPayment(pin1);
String enteredPin = sc.nextLine();
double amount = Double.parseDouble(sc.nextLine());
upi.pay(sender, receiver, amount, enteredPin);
sc.close();
}
}
