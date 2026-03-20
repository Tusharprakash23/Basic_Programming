package interviewPractice;

import java.util.Arrays;

public class Reverse_array {
    static void main(String[] args) {
        int[] a={1,2,3,4,5};
        int[] b= new int[a.length];
        System.out.println(Arrays.toString(a));
        int j=0;
        for(int i=a.length-1;i>=0;i--){
            b[j]=a[i];
            j++;
        }

        System.out.println(Arrays.toString(b));
    }
}
