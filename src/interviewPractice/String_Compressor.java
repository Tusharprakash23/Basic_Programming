package interviewPractice;

import java.util.Arrays;

public class String_Compressor {
    static void main(String[] args) {
        string_Compressor();
                System.out.println("");
        string_Decompressor();
        System.out.println("");
        first_NonRepeating_char();
        check_Anagram();
        PrintWordsStatement();
        CharFrequency();
        prime_Number();
        Fibonacci_series();
        swap_Number();
        Rev_StringBulider();
    }
    public static void string_Compressor(){
        String str="aabbbrrraaddjj";
        int count=1;
        for(int i=0;i<str.length();i++){
            if(i+1<str.length() && str.charAt(i)==str.charAt(i+1)){
                count++;
            }else {
                System.out.print(str.charAt(i)+""+count);
                count=1;
            }
        }
    }
    public static void string_Decompressor(){
        String str="a5b1r3a2d2j4";
        for(int i=0;i<str.length();i+=2){
            char ch=str.charAt(i);
            int num=Character.getNumericValue(str.charAt(i+1));
            for(int j=0;j<num;j++){
                System.out.print(ch);
            }
        }
    }
    public static void first_NonRepeating_char(){
        String str="swiss";
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);

            if(str.indexOf(ch)==str.lastIndexOf(ch)){
                System.out.println("Frist Non-repeating :- "+ ch);
                break;
            }
        }
    }
    public static void check_Anagram(){
        String s1 = "listen";
        String s2 = "silent";
        char[] a=s1.toCharArray();
        char[] b=s1.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        if(Arrays.equals(a,b)){
            System.out.println("Anagram");
        }else System.out.println("Not Anagram");
    }
    public static void PrintWordsStatement(){
        String sentence = "Java is very easy";
        String[] word=sentence.split(" ");
        for(String w: word){
            System.out.println(w);
        }
    }
    public static void CharFrequency(){
        String str = "banana";
        char ch = 'a';
        int count = 0;

        for(int i=0;i<str.length();i++){
            if(str.charAt(i)==ch){
                count++;
            }
        }
        System.out.println(count);
    }

    public static void prime_Number (){
        int a=7;
        int count=0;

        for(int i=1;i<=a;i++){
            if(a%i==0){
                count++;
            }
        }
        if(count==2){
            System.out.println(a+" is prime number");
        }else System.out.println(a+" not a prime number");
    }
    public static void Fibonacci_series(){
        int num=7;
        int a=0,b=1;
        for(int i=1;i<=num;i++){
            int c=a+b;
            System.out.println(a);
            a=b;
            b=c;
        }
    }
    public static void swap_Number(){
        int a=10,b=5;
        a=a+b;
        b=a-b;
        a=a-b;

        System.out.println(a+" "+b);
    }
    public static void Rev_StringBulider(){
        String str="Tushar";
        StringBuilder s=new StringBuilder(str);
        s.reverse();
        System.out.println(s);
    }
}
