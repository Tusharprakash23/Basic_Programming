import java.util.Arrays;
import java.util.Scanner;

public class ArrayPrint {
    public static void main(String[] args) {
        int [] a={1,2,3,4,5};
        System.out.println(Arrays.toString(a));
        System.out.println(display());
    }
    public static int display(){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b= sc.nextInt();
        //System.out.println(a+b);
        return a+b;
    }
}
