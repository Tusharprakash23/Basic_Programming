package exception;

import java.util.Scanner;

public class ExceptionDemo {
    public static void main(String[] args) {
        int x=accept("Enter the 1st number"),
                y=accept("Enter the 1st number");

//        if(x<18 && y<18){
//            throw new ArithmeticException("bhe chota admin sab");
//        }else{
//            System.out.println("ha aao good");
//        }
        try {
        double result=x / y;
        System.out.println(result);
        } catch (Exception e) {
            e.getMessage(); e.printStackTrace();
            System.out.println("Error");
            throw new RuntimeException(e);
        }
    }
    public static int accept(String message){
        int n=0;
        System.out.println(message);
        Scanner sc=new Scanner(System.in);
        if(sc.hasNextInt()){
            n=sc.nextInt();
        }
        return n;
    }
}
