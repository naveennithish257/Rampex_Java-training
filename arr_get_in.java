import java.util.Scanner;
import java.util.Arrays;

public class arr_get_in {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter the number: ");
            arr[i] = sc.nextInt();
        }

        System.out.println(Arrays.toString(arr));

        sc.close();
    }
}