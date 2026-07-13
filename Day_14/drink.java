package Day_14;

import java.util.Scanner;

public class drink {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;
        int quantity;
        float totalBill = 0;

        while (true) {

            System.out.println(" WELCOME ");
            System.out.println("1. Mazza  - Rs.20");
            System.out.println("2. Sprite - Rs.25");
            System.out.println("3. Pepsi  - Rs.30");
            System.out.println("4. Champa - Rs.10");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice == 5) {
                break;
            }

            System.out.print("Enter Quantity: ");
            quantity = sc.nextInt();

            DrinkItem d = null;

            switch (choice) {
                case 1:
                    d = new Mazza();
                    break;
                case 2:
                    d = new Sprite();
                    break;
                case 3:
                    d = new Pepsi();
                    break;
                case 4:
                    d = new Champa();
                    break;
                default:
                    System.out.println("Invalid Choice");
                    continue;
            }

            float bill = d.price * quantity;
            totalBill += bill;

            System.out.println("Drink : " + d.name);
            System.out.println("Price : Rs." + d.price);
            System.out.println("Quantity : " + quantity);
            System.out.println("Bill : Rs." + bill);
        }


        System.out.println("Total Bill = Rs." + totalBill);

        sc.close();
    }
}

class DrinkItem {
    String name;
    float price;
}

class Mazza extends DrinkItem {
    Mazza() {
        name = "Mazza";
        price = 20;
    }
}

class Sprite extends DrinkItem {
    Sprite() {
        name = "Sprite";
        price = 25;
    }
}

class Pepsi extends DrinkItem {
    Pepsi() {
        name = "Pepsi";
        price = 30;
    }
}

class Champa extends DrinkItem {
    Champa() {
        name = "Champa";
        price = 10;
    }
}