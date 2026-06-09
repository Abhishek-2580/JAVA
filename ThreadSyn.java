import java.util.*;
class Account{
	int balance;
	Account(int amount){
		balance=amount;
	}
	boolean issufficientBal(int Withdraw){
		if(balance>Withdraw){
			return true;
		}
		else{
			return false;
		}
	}
	void Withdraw(int amt ,String g1){
		balance=balance-amt;
		System.out.println(g1+"Transaction Successfully.");
		System.out.println(g1+"Current Balance is "+balance);
	}
}
class Customer implements Runnable{
	String m1;
	Account x1;
	Customer(Account j1,String h1){
		x1=j1;
		m1=h1;
	}
	public void run(){
		Scanner s1=new Scanner (System.in);
		synchronized(x1){
		System.out.println("Enter the amount to Withdraw for "+m1+":");
		int amt=s1.nextInt();
		if(x1.issufficientBal(amt)){
			x1.Withdraw(amt ,m1);
		}
		else{
			System.out.println("Insufficient Balance");
		}
	}
}
}
class ThreadSyn{
	public static void main(String []args){
		Account a1=new Account(5000);
		Customer c1=new Customer(a1,"Amit");
		Customer c2=new Customer(a1,"Sumit");
		Thread t1=new Thread(c1);
		Thread t2=new Thread(c2);
		t1.start();
		t2.start();
	}	
}
	

	
		
		
