import java.util.*;
@FunctionalInterface
interface Calculator{
    int operation(int a,int b);
}

public class Function_Inter {
    public static void main(String []args){
		Scanner sc=new Scanner(System.in);
		int num1=sc.nextInt();
		int num2=sc.nextInt();
        Calculator addition=(a,b)->a+b;
        Calculator subtraction=(a,b)->a-b;
        System.out.println(addition.operation(num1,num2));
         System.out.println(subtraction.operation(num1,num2));
		 Calculator Multiplication=(a,b)->a*b;
		 System.out.println(Multiplication.operation(num1,num2));
		 Calculator division =(a,b)->{
			 try{
				 return a/b;
			 }catch(Exception e){
				 System.out.println(e);
				 return 0;
			 }
		 };
		 System.out.println(division.operation(num1,num2));
		 sc.close();
	}
	
}
