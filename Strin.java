import java.util.*;
class Profile{
	void fun1(){
		System.out.println("Hello, I am your friend Abhishek");
	}
}

class Char{
	static void Abhi(){
		byte age=30;
		int ph_no=1234567890;
		long ph_no1=1234567890013434L;
		char letter='@';
		float pi=3.14F;
		boolean Age=true;
	    System.out.println(age);
		
	}
}
class Add{
	static void Add1(){
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		System.out.println("Multiply=" +a*+b*+c);
	}
}
class Multi{
	void Multi1(){
		Scanner sc=new Scanner(System.in);
		int Age=sc.nextInt();
		System.out.println("Your age=" +Age);
	}
}
		
class Strin{
	public static void main(String []args){
		String name= "Abhishek";
		String name1="Sah";
		String name2= name +" "+ "Kumar" +" "+ name1;
		System.out.println(name2);
		Profile P1=new Profile();
		P1.fun1();
		Char.Abhi();
		Add.Add1();
		Multi M1=new Multi();
		M1.Multi1();
	}
}
