package interviewPractice;

public class Thread_Practice {
    static void main() {
        SimpleThread t1=new SimpleThread();
        NormalThread t2=new NormalThread();
        t1.start();
        t2.start();

    }
}
class SimpleThread extends Thread{
    @Override
    public void run() {
        try{
            System.out.println("Thread sleep start");
            Thread.sleep(3000);
            System.out.println("Thread sleep over");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
class NormalThread extends Thread{
    @Override
    public void run() {
        try {
            System.out.println("New Thread is running");
            for (int i=0;i<=5;i++){
                System.out.println("THe thread mem:-"+i);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
