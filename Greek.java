import java.util.*;
class Greek{
	public static void main(String []args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the num:");
		int n=sc.nextInt();
		int fact=1;
		for(int i=1;i<=n;i++){
			fact=fact*i;
		}
		System.out.println(fact);
	}
}
class count{
	static void fun(){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the 2nd:");
		int n=sc.nextInt();
		int count=0;
		while(n>1){
			int d=n%10;
			count=count+1;
			n=n/10;
		}
		System.out.println(count);
	}
}

					