package day22;
import java.util.*;
public class sort {
    public static void main(String[] args){
        int[] arr = {5,1,2,2,5,9,4,9,8,7,3};
        bubblesort(arr);
        System.out.println(Arrays.toString(arr));

    }


    public static  void bubblesort(int[] arr){
        int n = arr.length;
        int temp = 0;
        for(int i = 0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){


                if(arr[j]>arr[j+1]){
                    temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }

    }



}
