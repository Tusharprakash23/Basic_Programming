public class Employee implements Comparable<Employee> {
    //default constructor

    public Employee() {

        totalEmployees++;

        nextId++;

        employeeId = nextId;

    }

    //2 parameter constructor

    public Employee(String name, float salary) {

        this.name = name;

        this.salary = salary;

        nextId++;

        employeeId = nextId;

        totalEmployees++;

    }

    //accessors

    public String getName() {

        return name;

    }

    public float getSalary() {

        return salary;

    }

    //mutators

    public void setName(String name) {

        this.name = name;

    }

    public void setSalary(float s) {

        salary = s;

    }

    public void display() {

        System.out.println("Employee ID:" + employeeId + ", Name: " + getName() + ", Salary:" + getSalary());

    }

    public static int getTotalEmployees() {

        return totalEmployees;

    }

    public static void setTotalEmployees(int totalEmployees) {

        Employee.totalEmployees = totalEmployees;

    }

    //static initialization block

    static {

        nextId = 1000;

    }

    //class fields

    private int employeeId;

    private String name;

    private float salary;

    private static int totalEmployees;

    private static int nextId;              // 1001, 1002 . . . .


    public static void main(String[] args) {
        //create Employee object
        Employee e;     // e is a reference variable
        e = new Employee();

        //set properties of Employee class
        e.setName("Vijay");
        e.setSalary(20000);

        //display an Employee instance data
        e.display();

        //instantiate the Employee class and display object fields data
        Employee e1 = new Employee("Ajay", 20000);
        e1.display();

        //instantiate the Employee class and display object fields data
        Employee e2 = new Employee("Vishal", 22000);
        e2.display();

        //display total employees
        System.out.println("Total Employees are: " + Employee.getTotalEmployees());
    }

    public int compareTo(Employee e) {
        if(salary < e.salary){
            return  -1;
        } else if (salary > e.salary) {
            return 1;
        }
        else return 0;
    }

    @Override
    public String toString() {
        return "ID:" + employeeId +
                ", Name:" + name +
                ", Salary:" + salary;
    }


}
