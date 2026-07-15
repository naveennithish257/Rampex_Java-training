package day20;
import java.util.*;
import java.util.stream.Collectors;
public class stapi {


    public static void main(String[] args){
        int arr[] = { 4,5,6,7,8,9,10,1,2,3};

        Arrays.stream(arr).filter((n)-> n%2!=0).sorted().forEach(n->System.out.println(n));

        ArrayList<Integer> li = new ArrayList<>(Arrays.asList(1,2,3,4));
       li.add(3);
     System.out.println(li.stream().sorted().collect(Collectors.toList()));

    }
}
