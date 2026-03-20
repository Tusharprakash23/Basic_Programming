package interviewPractice;

import java.util.ArrayList;
import java.util.List;

public class DEPT_NAME {
    static void main() {
        List<Emp> list = new ArrayList<>();
        list.add(new Emp(1, "Raj", "HR"));
        list.add(new Emp(2, "Raja", "HRs"));
        list.add(new Emp(3, "Raju", "MHR"));
    for(Emp e:list){
        if(e.dep.equals("HR") && e.name.equals("Raj")){
            System.out.println(e);
        }
    }
    }

}

class Emp{
        int id;
        String name;
        String dep;

        Emp(int id, String name,String dep){
            this.id=id;
            this.name=name;
            this.dep=dep;
        }

    @Override
    public String toString() {
        return id+" "+name+" "+dep;
    }
}
