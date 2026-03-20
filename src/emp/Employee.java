package emp;

public class Employee {

    private int id;
    private String name;

    public Employee() {
        System.out.println("Default Constructor");
    }

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    private void privateMethod() {
        System.out.println("Private method called");
    }

    public void display() {
        System.out.println(id + " " + name);
    }
}
