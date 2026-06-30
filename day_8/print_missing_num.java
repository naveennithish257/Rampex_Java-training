package day_8;

public class print_missing_num {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5, 6, 7, 8};
        int n = 8;

        int sum = n * (n + 1) / 2;
        int arrSum = 0;

        for (int i = 0; i < arr.length; i++) {
            arrSum += arr[i];
        }

        System.out.println("Missing number = " + (sum - arrSum));
    }



}
