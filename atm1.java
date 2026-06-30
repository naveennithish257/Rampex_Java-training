import java.util.Scanner;

class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int pin = 1234;
        int balance = 5000;

        System.out.print("Enter PIN: ");
        int p = sc.nextInt();

        if (p < 0 || p < 1000 || p > 9999) {
            System.out.println("Invalid PIN");
        }
        else if (p == pin) {
            System.out.print("Enter Amount: ");
            int amt = sc.nextInt();

            if (amt < 0) {
                System.out.println("Invalid Amount");
            }
            else {
                balance = balance - amt;
                System.out.println("Balance = " + balance);
            }
        }
        else {
            System.out.println("Wrong PIN");
        }

        sc.close();
    }
}