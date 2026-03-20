package interviewPractice;

public class PrimeNumber1_100 {
    static void main(String[] args) {
        for(int i=1;i<=1000;i++){
            int count=0;
            for(int j=1;j<=i;j++){
                if(i%j==0){
                    count++;
                }
            }
            if(count==2){
                System.out.println("Prime number ="+ i);
            }
        }
    }
}
