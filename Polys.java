//create the class printer. Overload a method called printDocument.one version takes an integer (number copies).
//the other takes a string (a secret message).
//create a parent class Appliance with a turnON()method.
//create a child class toaster that overrides turnOn() to say "Heating up bread".
//Test both in your main method.
class Printer{
	int printDocument(int a,int b){
		return a+b;
	}
	String printDocument(String a){
		return a;
	}
}
//2 question
class Appliance{
	void turnOn(){
		String Abhi="I am Abhishek Kumar Sah";
		System.out.println(Abhi)
	}
}
class Toaster extends Appliance{
	@Override
	void turnOn(){
		String Abhi="Heating up bread";
		System.out.println(Abhi);
	}
}

	
class Polys{
	public static void main(String []args){
		Printer p1=new Printer();
		System.out.println(p1.printDocument(2,4));
		System.out.println(p1.printDocument("I am Abhishek"));
		Toaster t1=new Toaster();
		t1.turnOn();
	}
}