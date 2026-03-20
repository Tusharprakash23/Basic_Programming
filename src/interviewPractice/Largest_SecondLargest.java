package interviewPractice;

public class Largest_SecondLargest {
    static void main(String[] args) {
        int a[]={18,32,2,3,111};
        int max=a[0];
        for(int i=1;i<a.length;i++){
            if(a[i]>max){
                max=a[i];
            }
        }
        System.out.println(max);

        int sec=a[0];
        for(int num:a){
            if(num>max){
                sec=max;
                max=num;
            }else if(num>sec && num!=max){
                sec=num;
            }
        }
        System.out.println(sec);

    }
}
