package interviewPractice;

import java.util.HashSet;

public class RemoveDuplicateArray {
    static void main(String[] args) {
        int[] a={12,23,14,25,12,23};

        HashSet<Integer> set=new HashSet<>();
        for(int num:a){
            set.add(num);
        }
        System.out.println(set);
    }
}
