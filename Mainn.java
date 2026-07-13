import java.util.Scanner;
class Mainn{
    public static void main(String[] arg){
        int sum = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number : ");
        int n = sc.nextInt();
        for(int i=1; i<=n; i++){
            sum = sum+i;
        }
        System.out.println(sum);
        sc.close();
    }
}