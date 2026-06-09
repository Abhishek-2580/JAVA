abstract class Shape{
    abstract double area();
}
class Circle extends Shape{
    @Override
    double area(){
        return 3.14 * 5 * 5;
    }
}
class Rectangle extends Shape{
    @Override
    double area(){
        return 5 * 10;
    }
}
public class Abstrcatpractice {
    public static void main(String []args){
        Circle c1=new Circle();
        System.out.println("Area of circle: " + c1.area());
        Rectangle r1=new Rectangle();
        System.out.println("Area of rectangle: " + r1.area());
    }
    
}
