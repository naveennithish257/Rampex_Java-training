import java.util.Scanner;
class User{
public static void main(String[] args){
String user = "Naveen";
String pass = "257";
Scanner sc = new Scanner(System.in);
System.out.print("Enter the Usernname: ");
String U = sc.nextLine();
System.out.print("Enter the Pass: ");
String P = sc.nextLine();
if(U.equals(user) && pass.equals(P) ){
System.out.println("WELCOME" + user);
}
else{
System.out.println("Invalid input");
}
sc.close();
}

}


