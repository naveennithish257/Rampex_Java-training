package Day19;

import java.util.HashMap;
import java.util.Map;

public class min_value {

    public static void main(String[] args) {

            HashMap<String, Integer> hm = new HashMap<>();
            hm.put("Kishore", 56);
            hm.put("priya", 48);
            hm.put("vignesh", 98);

        Map.Entry<String, Integer> first = hm.entrySet().iterator().next();
            int min = first.getValue();
            String name = first.getKey();

        for (Map.Entry<String, Integer> e : hm.entrySet()) {
                if(e.getValue()<min){
                    min=e.getValue();
                    name = e.getKey();
                }
            }
            System.out.println(min);
            System.out.println(name);
        }


}
