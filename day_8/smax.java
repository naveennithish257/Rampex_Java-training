package day_8;
import java.util.Arrays;

public class smax {
    public static void main(String[] args){

        int[] arr = {2, 0, 3, 0, 5};
        int[] result = new int[arr.length];
        int j = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                result[j] = arr[i];
                j++;
            }
        }

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i]);
        }

    }

}
