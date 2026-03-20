package collections;

import java.util.HashSet;
import java.util.Set;

public class HashSetDemo {
    public static void main(String[] args) {
        Set<String> p=new HashSet<>();
        p.add("C");;
        p.add("JAVA");;
        p.add("C#");;
        p.add("C++");;
        p.add("JAVA");;
        //printing ways
        System.out.println(p);
        for(String a : p){
            System.out.println(a);
        }
    }
}
