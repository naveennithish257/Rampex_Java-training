package day20;
import java.util.*;
import java.util.stream.Stream;
import java.util.stream.Collectors;


public class infiniteStream {
    public static void main(String[] args){
        Stream<String> s1 = Stream.of("rahul","Keerthi","Kishore" );
        System.out.println(s1.map(n->n.length()).reduce(0,(a,b)->a>b?a:b));
        Stream<String> s2 = Stream.of("rahul","Keerthi","Kishore" );
        System.out.println(s2.map(n->n.toUpperCase()).collect(Collectors.toList()));

    }
}
