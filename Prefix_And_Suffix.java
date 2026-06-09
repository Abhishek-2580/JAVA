import java.util.*;
public class Prefix_And_Suffix {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the N:");
        int N=sc.nextInt();
        System.out.println("enter the M:");
        int M=sc.nextInt();
        System.out.println("enter the S:");
        String S=sc.next();
        System.out.println("enter the T:");
        String T=sc.next();
         boolean isPrefix = T.startsWith(S); 
        boolean isSuffix = T.endsWith(S);
        if (isPrefix && isSuffix) {
            System.out.println(0);
        }
        else if(isPrefix){
            System.out.println(1);
        }
        else if(isSuffix){
            System.out.println(2);
        }
        else{
            System.out.println(3);
        }
        sc.close();
    }
}
