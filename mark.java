import java.util.Scanner;
import java.util.Arrays;
public class mark
{

    public static void main(String[] args){
        int[] marks = new int[5];
        Scanner Sc = new Scanner(System.in);
        int totalMarks = 0;
        for (int i= 0; i<marks.length;i++){
            System.out.print("Enter the Marks : ");
            marks[i] = Sc.nextInt();
            totalMarks =totalMarks + marks[i];       }
        System.out.println("Total marks : " + totalMarks );
    System.out.println(Arrays.toString(marks));
    }
}
