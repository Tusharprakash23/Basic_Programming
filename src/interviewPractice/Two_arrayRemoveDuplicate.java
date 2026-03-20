package interviewPractice;

import java.util.Arrays;
import java.util.HashSet;

public class Two_arrayRemoveDuplicate {
    static void main(String[] args) {
        int a[]={21,24,25};
        int b[]={25,23,22,24};

        HashSet<Integer> set=new HashSet<>();
        for(int num:a){
            set.add(num);
        }
        for(int num:b){
            set.add(num);
        }

        int result[]=new int[set.size()];
        int i=0;

        for(int num:set){
            result[i++]=num;
        }

        System.out.println(Arrays.toString(result));
//        for (int num:result){
//            System.out.println(Arrays.toString(num));
//        }

    }
}
