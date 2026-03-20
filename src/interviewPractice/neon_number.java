package interviewPractice;

public class neon_number {
    static void main(String[] args) {
        int num=9;
        int sq=num*num;
        int sum=0;

        while(sq!=0){
            int rem=sq%10;
            sum+=rem;
            sq/=10;

        }
        if(sum==num){
            System.out.println("neon Number");
        }else System.out.println("not a neon");
    }
}
