package Threads;

public class PrimeThread implements Runnable{
    public PrimeThread(int[] array){

        this.array=array;

        PrimeMain.display(array);

        PrimeMain.display(this.array);

        System.out.println(array[0]+ " to " + array[49]);

    }

    public PrimeThread(int[] array, String firstHalf) {

        this.name=firstHalf;

        this.array=array;

    }

    @Override

    public void run() {

        try {

            Thread.sleep(500);

            Prime prime = null;

            for(int i=0; i<array.length; i++){

                prime = new Prime(array[i]);

                prime.decidePrime();

                if(prime.isPrimeFlag())

                    System.out.print(prime.getNumber() +" ");

                Thread.sleep(50);

            }

        } catch (InterruptedException e) {

            throw new RuntimeException(e);

        }

        System.out.println("Thread terminated ........");

    }

    //class fields

    int[] array;

    String name;
}
