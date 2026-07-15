package day21.hometask;
import java.util.*;
import java.util.stream.Collectors;
public class sort_bylen {




        public static void main(String[] args) {

            List<String> list = Arrays.asList("Java", "SpringBoot", "SQL", "Microservices");

            List<String> result = list.stream()
                    .sorted(Comparator.comparing(String::length))
                    .collect(Collectors.toList());

            System.out.println(result);
        }


}
