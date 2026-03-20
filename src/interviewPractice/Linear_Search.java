package interviewPractice;

public class Linear_Search {
    static void main(String[] args) {
        int[] a={1,2,3,4,5};
        int target=5;
        for(int i=0;i<a.length;i++){
            if(a[i]==target){
                System.out.println("fount at index:- "+i);
            }
        }

    }
}
