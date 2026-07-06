import java.util.Scanner;
class Traffic{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter Signal : ");
String Colour = sc.nextLine();
switch(Colour){
case "Red":
System.out.println("STOP");
break;

case "Yellow":
System.out.println("Wait"); 
 break;

case "Green":
System.out.println("GO"); 
 break;

default:
System.out.println("Invalid Input");  break;

}
sc.close();
}
}