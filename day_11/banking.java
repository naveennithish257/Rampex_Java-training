package day_11;

public class banking {
    public static void main(String[] args) {

        bankAccount b1 = new bankAccount();

        b1.deposit(1000);
        System.out.println();

        b1.withdraw(200);
        System.out.println();

        System.out.println("Current Balance: " + b1.checkBalance());
    }
}

class bankAccount {
    String accName;
    int accNo;
    float balance;

    public void deposit(float amount) {
        balance = balance + amount;
        System.out.println("Amount deposited: " + amount +
                " Rs, Balance: " + balance);
    }

    public void withdraw(float amount) {
        balance = balance - amount;
        System.out.println("Amount withdrawn: " + amount +
                " Rs, Balance: " + balance);
    }

    public float checkBalance() {
        return balance;
    }
}