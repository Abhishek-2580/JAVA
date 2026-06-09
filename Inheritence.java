// Create a parent class Shape with a string varible color set to "red" .
// Then,Create a circle class that extends shape. In circle creates its own color variable set to "blue"
//Write a method in circle that prints both color super keywords.
class Shape{
	String color="Red";
}
//single level
class Circle extends Shape{
	String color="Blue";
	void Blue(){
		System.out.println(color);
		System.out.println(super.color);
	}
}
//Herarichal 
class Square extends Shape{
	String Name="Abhishek";
	void Name(){
		System.out.println(Name);
	}
}	
class Inheritence{
	public static void main(String []args){
		Circle c1=new Circle();
		c1.Blue();
		Square s1= new Square();
		s1.Name();
	}
}
