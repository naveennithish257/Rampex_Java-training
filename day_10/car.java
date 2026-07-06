package day_10;

public class car {
    String brand = " ";
    String model = " ";
    String colour = " ";

    public void drive(){
        System.out.println("driving");
    }
 public static void main(String[] args){
        car c1 = new car();
        c1.brand = "Audi";
        c1.model = "M4";
        c1.colour = "black";
        car c2 = new car();
     c2.colour = "blue";


        c1.drive();
        System.out.println(c1.brand);
     System.out.println(c1.model);
     System.out.println(c1.colour);
     System.out.println(c2.colour);
    }









}
