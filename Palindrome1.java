import java.util.*;
public class Palindrome1{
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        StringBuilder sb=new StringBuilder(str);
        sb.reverse();
        String str1=sb.toString();
    if(str.equals(str1)){
        System.out.println("It is a palindrome");

    }
    else{
        System.out.println("It is not a palindrome");
    }
    }
}
        