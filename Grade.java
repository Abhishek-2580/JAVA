import java.util.*;
class Grade{
	public static void main(String []args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Marks:");
		int marks=sc.nextInt();
		if (marks>=30 && marks<=30){
			System.out.println("Grade=D");
		}
		else if (marks>30 && marks<=60){
			System.out.println("Grade=C");
		}
		else if (marks>60 && marks<=70){
			System.out.println("Grade=B");
		}
		else if(marks>70 && marks<=100){
			System.out.println("Grade=A");
		}
		else{ 
			System.out.println("We try next time Best of luck");
		}
	}
}

		
