import java.util.Scanner;
class Swiggy11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Veg");
        System.out.println("2. Non-Veg");
        System.out.println("3. Desserts");
        System.out.println("4. Exit");

        int ch = sc.nextInt();

        switch (ch) {
            case 1:
                System.out.println("Veg Items");
                break;
            case 2:
                System.out.println("Non-Veg Items");
                break;
            case 3:
                System.out.println("Desserts");
                break;
            case 4:
                System.out.println("Exit");
                break;
            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}