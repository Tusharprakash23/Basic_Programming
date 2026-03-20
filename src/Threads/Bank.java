package Threads;

public class Bank {
    //2-parameter constructor

    public Bank(int totalAccounts, int[] balanceArray) {

        this.balanceArray = balanceArray;

        this.totalAccounts = totalAccounts;

    }

     /* bank object is shared among all 10 threads, its access needs to be synchronized

         synchronization is done by two ways:

             a) define method as synchronized

             b) using synchronized block

      */

    //method to transfer the amount from one a/c to another

    public void transfer(int from, int to, int amount ){

        //check the balance first

        if(balanceArray[from] < amount)     //if balance is less

            ;                               //skip

        else {

            //sufficient balance is available hence transfer

            balanceArray[from] -= amount;

            balanceArray[to] += amount;

            //increment transactions count

            transactions++;

            //display status after every 10000 transactions

            if (transactions % 10000 == 0)

                display();

        }

    }

    //accessor

    public int[] getBalanceArray(){

        return balanceArray;

    }

    //this method displays the status after every 10000 transactions

    public void display(){

        System.out.print("After "+transactions + " transactions the balance in bank is :");

        //calculate the total balance in the bank

        int totalBalance=0;

        for( int balance: balanceArray)

            totalBalance += balance;

        //display total balance of the bank (total of all a/c balances)

        System.out.println(totalBalance);

    }

    //class fields

    int[] balanceArray;

    int transactions;

    int totalAccounts;
}
