public class Account{

private String name;
private int pin; 
private int acc_num;
private double balance; 

public Account(String name, int pin, int acc_num, double balance){
    this.name = name;
    this.pin = pin;
    this.acc_num = acc_num;
    this.balance = balance;
}

    public double checkBalance() {
        return balance;
    }

    public boolean checkPin(int entered_pin) {
        if (entered_pin == pin) {
            return true;
        } else {
            return false;
        }
    }

    public void changePin(int new_pin) {
            pin = new_pin;
    }

    public void depositMoney(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdrawMoney(double amount) {
        if (balance >= amount) {
            balance -= amount;
        }
    }

    public void displayAccountDetails() {
    }
}