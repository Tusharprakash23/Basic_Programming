package reflection;

/*
To find out the information about the particular classes and interfaces
 */
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

//application class
public class ReflectionDemo {
    public static void main(String[] args){
        try {
            //load the class emp.Employee
            Class c = Class.forName("emp.Employee");
            c.getName();

            //using the loaded class referernce obtain the constructors of that class
            Constructor[] constructors = c.getConstructors();

            //use enhanced for loop to show constructors
            for( Constructor ctor:constructors)
                System.out.println(ctor);

            //public methods
//            System.out.println("Public Methods:");
//            Method[] publicMethods = c.getMethods(); // includes inherited methods
//
//            for (Method m : publicMethods) {
//                System.out.println(m);
//            }

            //private methods
//            System.out.println("Declared Methods (including private):");
//            Method[] declaredMethods = c.getDeclaredMethods();
//
//            for (Method m : declaredMethods) {
//                System.out.println(m);
//            }

            //private fields
//            System.out.println("Declared Fields (including private):");
//            Field[] declaredFields = c.getDeclaredFields();
//
//            for (Field f : declaredFields) {
//                System.out.println(f);
//            }

        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
