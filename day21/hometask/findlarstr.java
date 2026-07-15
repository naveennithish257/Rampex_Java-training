package day21.hometask;
import java.util.*;
public class findlarstr {




        public static void main(String[] args) {

            List<String> list = Arrays.asList("Java", "SpringBoot", "SQL", "Microservices");

            String longest = list.stream()
                    .max(Comparator.comparing(String::length))
                    .orElse("");

            System.out.println(longest);
        }




}
