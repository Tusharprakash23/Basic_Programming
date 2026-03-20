import java.util.Arrays;

public class SortingSearching {
    public static void main(String[] args) {
        //numeric array

        int[] arrayNums = { 23, 45, 11, 38, 17, 56, 41};

        Arrays.sort(arrayNums);

        displayArray(arrayNums);

        String[] arrayStrings = { "Good", "Better", "Best"};

        Arrays.sort(arrayStrings);

        displayarrayStringsArray(arrayStrings);

        Employee e1 = new Employee("Ajay", 21000);

        Employee e2 = new Employee("Vijay", 25000);

        Employee e3 = new Employee("Jay", 23000);

        Employee e4 = new Employee("Vikas", 20000);

        Employee[] empArray = {e1, e2, e3, e4};

        Arrays.sort(empArray);
        displayEmpArray(empArray);

        int value=Arrays.binarySearch(arrayNums, 38);
        System.out.println(value);

    }

    private static void displayEmpArray(Employee[] empArray) {

        for(Employee x : empArray)

            System.out.print(x + " ");

        System.out.println();

    }

    private static void displayarrayStringsArray(String[] arrayStrings) {

        for(String x : arrayStrings)

            System.out.print(x + " ");

        System.out.println();

    }

    private static void displayArray(int[] arrayNums) {

        for(int x : arrayNums)

            System.out.print(x);

        System.out.println();
    }

}
