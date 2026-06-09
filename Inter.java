interface Vehicle{
    void Start();
    void Stop();
}
class Car implements Vehicle{
   public void Start(){
    System.out.println("The Car is start");
    }
    public void Stop(){
        System.out.println("The car is Stop");
    }

}
class Bike implements Vehicle{
    public void Start(){
        System.out.println("The Bike is start");
    }
    public void Stop(){
        System.out.println("The bike is stop");
    }
}

public class Inter {
    public static void main(String []args){
        Car c1=new Car();
        c1.Start();
        c1.Stop();
        Bike b1=new Bike();
        b1.Start();
        b1.Stop();

    }
}
