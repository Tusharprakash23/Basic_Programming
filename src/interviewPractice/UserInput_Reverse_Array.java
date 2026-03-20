package interviewPractice;

import java.util.Arrays;
import java.util.Scanner;

public class UserInput_Reverse_Array {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of array:- ");
        int size=sc.nextInt();

        int[] a=new int[size];
        int[] b=new int[size];

        for(int i=0;i<size;i++){
            a[i]=sc.nextInt();
        }
        int j=0;
        for(int i=a.length-1;i>=0;i--){
            b[j]=a[i];
            j++;
        }
        System.out.println(Arrays.toString(b));
    }
}
