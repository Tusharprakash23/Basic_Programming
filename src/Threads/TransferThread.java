package Threads;

public class TransferThread extends Thread{
    int fromAccount;

    static int balance;

    Bank bank;      //composition
    //2-parameter constructor

    TransferThread(int acNo, int balance, Bank bank){

        TransferThread.balance =balance;

        fromAccount = acNo-1;

        this.bank=bank;

    }

    //overridden method

    public void run(){

        //local variables

        int tarnsferAmount;

        int toAccount;

        //System.out.println("run() invoked ......");

        //continous loop

        while(true){

            //generate the amount tobe transferred as a random number

            tarnsferAmount = (int) (Math.random() * 10000); //1...9999

            //generate the ac. number to whome to transfer as  a random number

            toAccount = (int) (Math.random() * 10);         //0...9

            //transfer the amount

            bank.transfer(fromAccount, toAccount, tarnsferAmount);

            try {

                Thread.sleep(1);

            } catch (InterruptedException e) {

                throw new RuntimeException(e);

            }

        }

    }

    //class fields

}
