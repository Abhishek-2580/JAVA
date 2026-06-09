interface Dogs{
    void sound();
}
interface Cat{
    void sound();
}
class Puppy implements Dogs,Cat{
    public void sound(){
        System.out.println("The puppy is woolf.");
    }
}


public class Inter1 {
    public static void main(String []args){
        Puppy p1=new Puppy();
        p1.sound();

    }
}
