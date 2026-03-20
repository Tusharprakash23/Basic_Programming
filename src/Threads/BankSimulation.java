package Threads;

public class BankSimulation {
    public static void main(String[] args){

        System.out.println("START");

        //local variable declaration

        final int TOTAL_ACCOUNTS = 10 ;

        final int INITIAL_BALANCE = 10000;

        int[] balanceArray = new int[TOTAL_ACCOUNTS];

        Bank bank = new Bank(TOTAL_ACCOUNTS, balanceArray);

        //loop to create a separate thread for each account

        for(int i=0; i<10; i++){

            balanceArray[i] = INITIAL_BALANCE; //initialize balance for each account

            //instantiate the transfer thread

            TransferThread t = new TransferThread(i+1,balanceArray[i], bank);

            //set the priority

            if(i%3 == 0)    //some threads has been given the priority

                t.setPriority(Thread.NORM_PRIORITY + 3 );   //8 => 3, 6, 9, 0

            else if(i%2 == 0)    //some threads has been given the priority

                t.setPriority(Thread.NORM_PRIORITY + 2 );  //7 => 2, 4, 8

            //5 => 1, 5, 7

            //start transfer transactions

            t.start();

            System.out.println("STOP");

        }

    }
    public synchronized void transfer(int from , int to , int amount) throws InterruptedException{

    }

}
