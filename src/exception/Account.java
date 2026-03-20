package exception;

import javax.naming.InsufficientResourcesException;

public class Account {
Account(int accountNumber,float balance){
    this.accountNumber=accountNumber;
    this.balance=balance;
}
    private int accountNumber;
    private float balance;

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    public void credit(int accountNumber,float amount){
        this.balance=this.balance+amount;
    }
    public void debit(int accountNumber,float amount) throws InsufficientBalanceException{
        if(amount>balance){
             String message="Can not withdraw amount, no sufficient balance !";
            InsufficientBalanceException insufficientBalanceException = new InsufficientBalanceException(message);
            throw   insufficientBalanceException;
        }
        this.balance=this.balance-amount;
    }
}
