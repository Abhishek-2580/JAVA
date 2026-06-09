import java.util.*;
public class StringProgram{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the word");
        String str=sc.next();
        int n=str.length();
        for(int i=0;i<n;i++){
            char ch = str.charAt(i);
            if(ch=='i'||ch=='e'||ch=='o'||ch=='a'||ch=='u'){
             System.out.println(ch);
            }
    }
}
}
