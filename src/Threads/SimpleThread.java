package Threads;

public class SimpleThread extends Thread {

    // Constructor
    public SimpleThread(String threadName){
        super(threadName);
    }

    // Code that the new thread will run
    @Override
    public void run(){
        int counter = 0;

        while(counter < 10){   // ✅ stops automatically
            System.out.println(getName() + " running... counter = " + counter);
            counter++;

            try{
                Thread.sleep(500); // sleep for 0.5 sec
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println(getName() + " finished!");
    }

    public static void main(String[] args) throws InterruptedException {

        System.out.println("START");

        // Main thread work
        for(int i=0; i<5; i++) {

            System.out.println("Main thread running, i = " + i);
            Thread.sleep(1000); // 1 second
        }

        // Create new thread
        SimpleThread t1 = new SimpleThread("First-Thread");
        t1.start();   // ✅ creates real multithreading

        // Main thread continues
        for(int i=0; i<5; i++){
            System.out.println("Main thread continues, i = " + i);
            Thread.sleep(1000);
        }

        // Wait for child thread to finish
        t1.join();   // ⭐ VERY IMPORTANT

        System.out.println("STOP");
    }
}
