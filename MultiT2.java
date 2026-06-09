class Process extends Thread{
	public void run(){
		for(int i=0;i<10;i++){
			System.out.println("Process:"+i);
		}
	}
}
class Process1 extends Thread{
	public void run(){
		for(int i=0;i<10;i++){
		System.out.println("Process1:"+i);
		}
	}
}
class MultiT2{
  public static void main(String []args){
	  Process p1=new Process();
	  Process1 p2=new Process1();
	  p1.start();
	  p2.start();
  }
}
