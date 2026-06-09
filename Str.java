import java.util.*;
class Str{
	public static void main(String []args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String:");
		String name=sc.next();
		int n=name.length();
		for (int i = 0; i <n; i++){
		char ch=name.charAt(i);
			if(ch=='a' ||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
				System.out.print(ch);
			}

		}
		System.out.print(n-2);
	}
}
			