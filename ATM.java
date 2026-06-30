import java.util.Scanner;
class ATM{
public static void main(String[] args){
String Card = "BUDDY";
int Pin = 1234;
int Balance = 1000;
System.out.print("Insert Your Card :  ");
Scanner sc = new Scanner(System.in);
String Card1 = sc.nextLine();
String cardDetails = sc.nextLine();
if(Card.equals(Card1)){
System.out.println("Enter your Pin :  ");
int PIN = sc.nextInt();
if(Pin.equals(PIN)){
System.out.print("Enter amount to withdraw : ");
int Amount = sc.nextInt();
if(Amount < Balance)
System.out.println(Amount + " is debited successfully");
}

else{
System.out.println("Invalid Credintial");
}
