import java.util.*;
class Str{
	static void fun(){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String:");
		String name=sc.next();
		int a=name.length();
		for(int i=0;i<a;i++){
		   System.out.print(i);
		}
	}
}

		
		
		
class Array{
	public static void main(String []args){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a=0;
		System.out.println(a);
		int b=1;
		System.out.println(b);
		for (int i=2;i<=n;i++){
			int c=a+b;
			a=b;
			b=c;
		System.out.println(c);
		Str.fun();
		}
	}
}

		