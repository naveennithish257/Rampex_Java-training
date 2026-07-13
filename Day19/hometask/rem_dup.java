package Day19.hometask;
import java.util.Arrays;
import java.util.stream.Collectors;
public class rem_dup {




        public static void main(String[] args) {

            int[] arr = {10, 20, 30, 20, 40, 10, 50, 30};

            System.out.println(
                    Arrays.stream(arr)
                            .distinct()
                            .boxed()
                            .collect(Collectors.toList())
            );
        }
    }

