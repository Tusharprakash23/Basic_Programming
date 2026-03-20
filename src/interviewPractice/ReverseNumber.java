package interviewPractice;

public class ReverseNumber {
    static void main(String[] args) {
        int num=1643;
        int temp=num;

        int rev=0,rem;

        while(temp !=0){
            rem=temp%10;
            rev=rev*10+rem;
            temp/=10;
        }
        System.out.println("The orignal number is "+ num+" reverse number is"+ rev);
    }
}
