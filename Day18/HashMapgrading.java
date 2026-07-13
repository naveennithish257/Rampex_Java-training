package Day18;

import java.util.HashMap;

public class HashMapgrading {
    public static void main(String[] args){
        HashMap<String,Integer> markList = new HashMap<>();
            markList.put("ram",36);
        markList.put("Kishore",56);
        markList.put("priya",48);
        markList.put("vignesh",98);


        int max = 0;
        for( int mark: markList.values()){

            if(mark>max){
                max = mark;
            }

            System.out.println(mark);

        }
        System.out.println("Maximum mark is : " +max);

    }

}
