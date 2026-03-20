package interviewPractice;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DuplicateValueUsignSteam {
    static void main() {
        List<Subject> list=new ArrayList<>();
        list.add(new Subject(1,"English",2));
        list.add(new Subject(2,"English",2));
        list.add(new Subject(3,"Scie",2));

        Set<String> set=new HashSet<>();

        list.stream()
                .filter(s-> set.add(s.name))
                .forEach(System.out::println);
    }
}
class Subject{
    int code;
    String name;
    int grade;

    Subject(int code,String name,int grade){
        this.code=code;
        this.name=name;
        this.grade=grade;
    }

    @Override
    public String toString() {
        return code+""+name+""+grade;
    }
}