import java.util.*;
class Reverse{
	static void fun1(){
		
	   Scanner sc=new Scanner(System.in);
	   System.out.println("Enter the num:");
	   int n=sc.nextInt();
	   for(int i=1;i<=n;i++){
		 System.out.println(i);
	   }
	   
	}
}
class Even{
	static void fun(){
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the num:");
		int a=sc.nextInt();
		for(int i=1;i<=a;i++){
			if(a%2==0){
	System.out.println("Even");		

			}
			else{
	System.out.println("odd");
			}
		}
		
	}
}

				
class Loop1{
	public static void main(String []args){
		
		Reverse.fun1();
		Even.fun();
		
	}
}

		