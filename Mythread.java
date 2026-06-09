import java.util.*;

class My extends Thread{
	@Override 
	public void run(){
		for(int i=1;i<=3;i++){
			System.out.println(i);
			try{
				Thread.sleep(500);
			}catch(InterruptedException e){
				System.out.println("thread interrupted");
			}
		}
	}
}
class Myrunnable implements Runnable{
	@Override
	public void run(){
		for(int i=1;i<=3;i++){
			System.out.println(i);
			try{
				Thread.sleep(500);
			}catch(InterruptedException e){
				System.out.println("thread interrupted");
			}
		}
	}
}
	
class Mythread{
	public static void main(String []args){
		My m1=new My();
		m1.run();
		Myrunnable m2=new Myrunnable();
		m2.run();
		
	}
}

		
		
