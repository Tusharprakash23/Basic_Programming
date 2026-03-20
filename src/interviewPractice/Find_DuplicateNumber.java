package interviewPractice;

import java.util.HashSet;

public class Find_DuplicateNumber {
    public static void main(String[] args) {
        int[] a={21,23,21,23,24,2,3,4};
        HashSet<Integer> set=new HashSet<>();
//            use for loop if need index
//        for(int i=0;i<a.length;i++){
//            if(!set.add(a[i])){
//                System.out.println("Duplicate " + a[i] + "  Duplicate Index:- "+ i);
//            }
//        }

//        use for each if only print the value
        for(int num:a){
            if(!set.add(num)){
                System.out.println("Duplicate numbers are :-- "+num);
            }
        }
        brutforcemethod(a);
    }
    public static void brutforcemethod(int[] a){
        System.out.println("Using Brut Force method");
        for(int i=0;i<a.length;i++){
            for (int j=i+1;j<a.length;j++){
                if((a[i]==a[j])&&(i!=j)){
                    System.out.print(a[j]+" ");
                }
            }
        }
    }
}
