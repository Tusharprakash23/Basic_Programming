package interviewPractice;

import java.util.LinkedHashSet;

public class Remove_Duplicate_Characters {
    static void main(String[] args) {
        String str="Tussharr";
        LinkedHashSet<Character> set=new LinkedHashSet<>();
        for(char ch:str.toCharArray()){
            set.add(ch);
        }

        System.out.println(set);

        for(char ch:set){
            System.out.print(ch);
        }
    }

}
