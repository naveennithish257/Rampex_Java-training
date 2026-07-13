package day_12;

public class BankingOop {

    public static void main(String[] args) {

        SbiAccount n1 = new SbiAccount();

        System.out.println("Initial Balance: " + n1.checkBalance());

        n1.deposit(1000);

        System.out.println("Balance after deposit: " + n1.getBalance());

        n1.setName("Krithik");
        System.out.println("Account Holder: " + n1.getName());

        n1.withdraw(500);

        System.out.println("Balance after withdrawal: " + n1.getBalance());
    }
}

// Interface
interface Bank {

    void deposit(float amount);

    void withdraw(float amount);

    float checkBalance();
}

// Implementing Interface
class SbiAccount implements Bank {

    private String accName;
    private int accId;
    private float balance;

    public String getName() {
        return accName;
    }

    public int getAccId() {
        return accId;
    }

    public float getBalance() {
        return balance;
    }

    public void setName(String accName) {
        this.accName = accName;
    }

    public void setAccId(int id) {
        this.accId = id;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    @Override
    public void deposit(float amount) {
        balance += amount;
        System.out.println("Amount Deposited: " + amount);
    }

    @Override
    public void withdraw(float amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Amount Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    @Override
    public float checkBalance() {
        return balance;
    }
}