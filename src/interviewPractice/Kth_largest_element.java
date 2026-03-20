package interviewPractice;

import java.util.Arrays;

public class Kth_largest_element {
    static void main(String[] args) {
        int[] a={4,7,54,3,2,6,9,1};
        int k=3;
        for(int i=0;i<a.length-1;i++){
            for(int j=i+1;j<a.length;j++){
                if(a[i]>a[j]){
                    int temp=a[i];
                    a[i]=a[j];
                    a[j]=temp;
                }
            }
            if(i==k){
                System.out.println(a[i]);
                break;
            }
        }
        System.out.println(Arrays.toString(a));
    }
}
