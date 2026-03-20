package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList arrayList = new ArrayList();
        ArrayList<String> proLang = new ArrayList<String>();

        proLang.add("C");
        proLang.add("C++");
        proLang.add("JAVA");
        proLang.add("Python");

        System.out.println(proLang);
        Iterator<String> it = proLang.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        System.out.println("------- LinkeList ------");

        //linked list is created using existing array list

        LinkedList<String> list = new LinkedList<>(proLang);

        //traverse forward

        ListIterator<String> listIterator = list.listIterator();

        while (listIterator.hasNext())

            System.out.println(listIterator.next());

        //traverse backward

        while(listIterator.hasPrevious())

            System.out.println(listIterator.previous());

    }
}
