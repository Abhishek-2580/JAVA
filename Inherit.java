// Single Ineritence
class Animal{
	void Eats(){
		System.out.println("The Animals eats food.");
	}
}
class Dog extends Animal{
	void bark(){
		System.out.println("The Dog Barks, Woof!.");
	}
}
// Multilevel Inheritence
class Puppy extends Dog{
	void cute(){
		System.out.println("Puppy is cute.");
	}
}
// Hierarichical inheritence
class Cat extends Animal{
	void Meow(){
		System.out.println("The cats Meowww!.");
	}
}
class Inherit{
	public static void main(String []args){
		Dog d1=new Dog();
		d1.bark();
		d1.Eats();
		Puppy p1=new Puppy();
		p1.cute();
		Cat c1=new Cat();
		c1.Meow();
	}
}


	
