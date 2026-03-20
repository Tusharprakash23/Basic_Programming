package Threads;

public class Prime {
    public Prime(int number){

        this.number=number;

        primeFlag=true;

    }

    public int getNumber(){

        return number;

    }

    public boolean isPrimeFlag(){

        return primeFlag;

    }

    public void setNumber(int number){

        this.number=number;

    }

    public void setPrimeFlag(boolean primeFlag){

        this.primeFlag = primeFlag;

    }

    public void decidePrime(){

        int d=2;

        do{

            if(number % d++ == 0)

                primeFlag=false;

        }while ( d<number && primeFlag);

        primeFlag = d == number;

    }

    //class fields

    private int number;

    private Boolean primeFlag;
}
