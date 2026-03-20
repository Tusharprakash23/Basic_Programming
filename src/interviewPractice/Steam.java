package interviewPractice;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Steam {
    static void main() {
        int[] a={1,2,3,4,5};
        ArrayList<Integer> list=new ArrayList<>();
        for(int num:a){
            list.add(num);
        }
        System.out.println("Original List:- "+list);
        List<Integer> filterdata=list.stream()
                .filter(n-> n>2)
                .collect(Collectors.toList());

        System.out.println("Filter list"+ filterdata);
//        list.forEach(System.out::println);
    }
}
