package interviewPractice;

public class FibonaciSerie {
    static void main(String[] args) {
        int num=20;
        int a=0,b=1;
        int c;
        for(int i=1;i<=num;i++){
            c=a+b;
            System.out.println(a);
            a=b;
            b=c;
        }
    }
}
