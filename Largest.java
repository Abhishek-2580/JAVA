import java.util.*;
class Largest{
	public static void main(String []args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the num a,b,and c:");
	    int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		if(a>b && a>c){
			System.out.println("largest num:a");
		}
		else if(b>a && b>c){
			System.out.println("largest num:b");
		}
		else if(c>a && c>b){
			System.out.println("largest num:c");
		}
		else{
			System.out.println("wrong");
		}
	}
}

		