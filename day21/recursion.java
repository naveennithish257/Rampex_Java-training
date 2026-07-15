package day21;

public class recursion {
    public static void main(String[] args){

        int a = 6;
        fun(a);
    }


    public static void fun(int a){
if(a==1){
    return;
}
        a--;
    System.out.println(a);
        fun(a);

    }





}
