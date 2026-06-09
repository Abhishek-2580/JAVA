abstract class Animal{
    abstract void sound();
    public void Sleep(){
        System.out.println("The Animal is sleeping.");
    }
}
class Horse extends Animal{
    @Override
    public void Sleep(){
        System.out.println("Horse is sleep");
        
    }
    @Override
    void sound(){
        System.out.println("Horse is neight");
    }

}

public class Abstract {
    public static void main(String []args){
        Horse h1=new Horse();
        h1.Sleep();
        h1.sound();
    }
    
}
