import java.util.Scanner;

class Swiggy1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Veg");
        System.out.println("2. Non-Veg");
        System.out.println("3. Desserts");
        System.out.println("4. Exit");

        int ch = sc.nextInt();

        if (ch == 1)
            System.out.println("Veg Items");
        else if (ch == 2)
            System.out.println("Non-Veg Items");
        else if (ch == 3)
            System.out.println("Desserts");
        else if (ch == 4)
            System.out.println("Exit");
        else
            System.out.println("Invalid Choice");

        sc.close();
    }
}