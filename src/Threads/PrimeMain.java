//Program     :   To run two threads to decide and display prime numbers from two set of numbers
package Threads;

public class PrimeMain {
    public static void main(String[] args) {

        System.out.println("START");

        //create two arrays

        int[] array1, array2;

        array1 = populate(1, 50);

        array2 = populate(51, 100);

        //        display(array1);      For testing

        //        display(array2);

        Runnable runref1 = new PrimeThread(array1, "firstHalf");

        Thread t1 = new Thread(runref1);

        Runnable runref2 = new PrimeThread(array2, "secondHalf");

        Thread t2 = new Thread(runref2);

        t1.start();

        t2.start();

        System.out.println("STOP");

    }

    public static void display(int[] array) {

        System.out.println("Array elements are:");

        for( int x: array)

            System.out.print(x);

        System.out.println();

    }

    private static int[] populate(int start, int end) {

        int[] array = new int[50];

        for (int value = start, index=0 ; value <= end; value++)

            array[index++] = value;

        return array;

    }
}

