package interviewPractice;

public class Find_Missing_Number {
    static void main(String[] args) {
        int[] arr={1,2,3,5};

        int sum=0;
        for(int num:arr){
            sum+=num;
        }
//        int s=0;
//        for(int i=0;i<arr.length;i++){
//            s+=arr[i];
//        }
//        System.out.println(s);
        int n=arr.length+1;
        int hooped=(n*(n+1))/2;
        System.out.println(hooped-sum);
    }
}
