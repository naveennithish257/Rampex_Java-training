package day_12;

public class BankingOop {

    public static void main(String[] args){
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

interface rbi {
    void deposit(float amount);
    void withdraw(float amount);
    float checkBalance();
}

class SbiAccount implements rbi {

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
        System.out.println("Amount deposited: " + amount +
                " | Account: " + accName +
                " | Remaining balance: " + balance);
    }

    @Override
    public void withdraw(float amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Amount withdrawn: " + amount +
                    " | Remaining balance: " + balance);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    @Override
    public float checkBalance() {
        return balance;
    }
}