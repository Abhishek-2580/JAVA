class S{
    
 void A(){
    Integer a1=200;
    Integer a2=200;
    //reference of object
    if(a1.equals(a2)){
        System.out.println(true);
    }
    else{
        System.out.println(false);

    }
    //autoboxing
    System.out.println(Integer.valueOf(10));
    //unboxing
    Integer y=a1;
}
}
public class Second {
    public static void main(String[] args) {
        S s1=new S();
        s1.A();
        
    }
    
}
