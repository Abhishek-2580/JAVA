class Calculator{
	int add(int a,int b){
		return a+b;
	}
	double add(double a,double b){
		return a+b;
	}
	int add(int a,int b, int c){
		return a+b+c;
	}
}
class Advance extends Calculator{
	@Override
	int add(int a,int b){
		return a+b+10;
	}
}
class Poly{
	public static void main(String []args){
		Calculator c1=new Calculator();
		System.out.println(c1.add(2,4));
		Advance a=new Advance();
		System.out.println(a.add(10,2));
	}
}