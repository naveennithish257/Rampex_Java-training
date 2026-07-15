package day21;
import java.util.*;
public class sumofN{



        public static void main(String[] args) {
            int[] arr = {10, 20, 30, 40};

            int sum = Arrays.stream(arr).sum();

            System.out.println(sum);
        }

}

