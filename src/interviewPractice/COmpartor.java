package interviewPractice;

import emp.Employee;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class COmpartor {
    static void main() {
        List<Employe> list=new ArrayList<>();

        list.add(new Employe(1,"Tushar",233.5));
        list.add(new Employe(2,"Salor",231.3));
        list.add(new Employe(3,"Smith",241.4));

        Collections.sort(list,(e1,e2)->Double.compare(e1.sal,e2.sal));

        list.forEach(System.out::println);


    }
}

class Employe{
    int id;
    String name;
    double sal;


    Employe(int id,String name,Double sal){
        this.id=id;
        this.name=name;
        this.sal=sal;
    }

    @Override
    public String toString() {
        return name+" "+id+" "+sal;
    }
}