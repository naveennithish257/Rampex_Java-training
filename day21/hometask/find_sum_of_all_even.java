package day21.hometask;
import java.util.*;
public class find_sum_of_all_even {




        public static void main(String[] args) {

            List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8);

            int sum = list.stream()
                    .filter(n -> n % 2 == 0)
                    .mapToInt(Integer::intValue)
                    .sum();

            System.out.println(sum);
        }

}
