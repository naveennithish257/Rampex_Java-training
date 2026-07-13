package Day18;
import java.util.ArrayDeque;
public class queue {

    public static void main(String[] args){


        String[] task = { "Download","Compile","Task","Deploy"};
        ArrayDeque<String> dq = new ArrayDeque<>();
        for(String t : task){
            dq.add(t);
        }
        for(String t: dq){
            System.out.print(t + "->");
        }


    }









}
