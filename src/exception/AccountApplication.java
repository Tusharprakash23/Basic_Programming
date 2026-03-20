package exception;

import java.util.Scanner;

public class AccountApplication {
   public static void main(String[] args){
       Account account1 = new Account(1,10000);
       char response = 'Y';
       do{
           int accountNumber = acceptAccountNumber("Enter Account Number");
           char transactionType= acceptTransactionType("Enter transaction Type");
           float amount = acceptAccount("Enter Amount");
            try {
                if (transactionType == 'D') {
                    account1.debit(accountNumber, amount);
                } else if (transactionType == 'W') {
                    account1.credit(accountNumber, amount);
                } else {
                    System.out.println("Invalid Transaction Type");
                }
                System.out.println("Balance Amount :" + account1.getBalance());
            }catch (InsufficientBalanceException e){
                System.out.println("ERROR: " + e.getMessage());
            }
           response =acceptResponse("Do you want to continue (Y/N) : ");
       }while(response == 'Y');{
           System.out.println("STOP");
       }
    }

    private static char acceptResponse(String message) {
        System.out.print(message);
        Scanner sc = new Scanner(System.in);
        String str="Y";
        if(sc.hasNext())
            str = sc.next();
        return str.charAt(0);
    }

    private static float acceptAccount(String message) {
        System.out.print(message);
        Scanner sc = new Scanner(System.in);
        float amount=0.0f;
        if(sc.hasNextInt())
            amount = sc.nextFloat();
        return amount;
    }

    private static char acceptTransactionType(String message) {
        System.out.print(message);
        Scanner sc = new Scanner(System.in);
        String str="D";
        if(sc.hasNext())
            str = sc.next();
        return str.charAt(0);
    }

    private static int acceptAccountNumber(String message) {
        System.out.print(message);
        Scanner sc = new Scanner(System.in);
        int accno=1;
        if(sc.hasNextFloat())
            accno = sc.nextInt();

        return accno;
    }
}
