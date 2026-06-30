import java.util.Scanner;
class Conditional{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.print("Enter the Mark: ");
int a=sc.nextInt();
if(a>90 &&a<=100 ){
System.out.println("A grade");
}
else if(a>81 && a<=90){
System.out.println("B grade");
}
else if(a>65 && a<=80){
System.out.println("C grade");
}
else if(a>=0 && a<65){
System.out.print("Fail");
}
else if(a<0 || a>100){
System.out.println("Invalid input");
}
sc.close();
}
}