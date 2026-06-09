class Wheels{
    int wheels;
    String color;
    String engine;
    void run(){
        System.out.println("running");
    }
    void Break(){
        System.out.println("Apply break to stop the vehicle");
    }
}
class Car extends Wheels{
    Car(){
    super();
    }
    void Car1(){
        System.out.println("car it is");
    }

}

public class Vehicle {
    public static void main(String[] args) {
        Car c1=new Car();
        
    }
}
