package interviewPractice;

public class Armstrong_Number {
    static void main(String[] args) {
        int num=153;
        int temp=num;
        int sum=0,rem;

        while(temp!=0){
            rem=temp%10;
            sum+=(rem*rem*rem);
            temp/=10;
        }
        System.out.println(sum);
        if(num==sum){
            System.out.println("Armstrong Number");
        }else System.out.println("Not a armstrong number");
    }
}
