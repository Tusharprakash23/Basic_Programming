package interviewPractice;

import java.util.Arrays;

public class Bubble_sort {
    static void main(String[] args) {
        int a[]={2,6,4,7,3,8,1};
        int target=7;
        bubble_sort(a);
        //Binary_search
        System.out.println("element present at index:- "+Binary_Search(a,target));
    }
    public static void bubble_sort(int a[]){
        for(int i=0;i<a.length-1;i++){
            for(int j=0;j<a.length-1-i;j++){
                if(a[j]>a[j+1]){
                    int temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                }
            }
        }
        System.out.println(Arrays.toString(a));
    }
    public static int Binary_Search(int[] a,int target){
        int low=0,high=a.length-1;
        while (low<=high){
            int mid=(low+high)/2;

            if(a[mid]==target){
                return mid;
            }

            if(a[mid]>target){
                high=mid-1;
            }else low=mid+1;
        }
        return -1;
    }
}
