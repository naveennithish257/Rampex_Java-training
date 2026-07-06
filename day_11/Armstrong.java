package day_11;
import java.util.Scanner;
public class Armstrong {

    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     System.out.println("Enter the number : ");
     int num = sc.nextInt();

     int original = num;
     int digits = String.valueOf(num).length();
     int sum = 0;

     while(num>0){
         int digit = num%10;
         sum+= Math.pow(digit,digits);
         num /= 10;
     }
     if(sum == original){
         System.out.println(original + "The number is armstrong");
     }else{
         System.out.println(original + "is not the armstrong number");
     }

    }


}
