import java.util.Scanner;
class Conditional{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int a=sc.nextInt();
if(a>90){
System.out.println("Greater than 90");
}
else if(a>50){
System.out.println("greater than 50");
}
else if(a>10){
System.out.println("greater than 10");
}
else
System.out.print("less than 10");
sc.close("Enter");
}
}