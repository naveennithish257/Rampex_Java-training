import java.util.Scanner;

public class ATMPr {
    public static void main(String[] args) {

        String card = "BUDDY";
        int pin = 1234;
        int balance = 1000;

        Scanner sc = new Scanner(System.in);

        System.out.print("Insert Your Card: ");
        String card1 = sc.nextLine();

        if (card.equals(card1)) {

            System.out.print("Enter Your PIN: ");
            int PIN = sc.nextInt();

            if (pin == PIN) {

                System.out.print("Enter Amount to Withdraw: ");
                int amount = sc.nextInt();

                if (amount <= balance) {
                    balance = balance - amount;
                    System.out.println(amount + " is debited successfully.");
                    System.out.println("Remaining Balance: " + balance);
                } else {
                    System.out.println("Insufficient Balance.");
                }

            } else {
                System.out.println("Invalid PIN.");
            }

        } else {
            System.out.println("Invalid Card.");
        }

        sc.close();
    }
}