package interviewPractice;

import java.util.Scanner;

public class PalindromeString {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string");
        String name=sc.nextLine();
        String rev="";

        for(int i=name.length()-1;i>=0;i--){
            rev=rev+name.charAt(i);
        }

        if (name.equals(rev)){
            System.out.println("Palindrome String");
        }else System.out.println("Not a palindroem String");
    }
}
