import java.util.*;
public class List1{
    public static void main(String []args){
        List<Integer>num=new ArrayList<>();
        List<Integer>num1=new ArrayList<>();
        num.add(5);
        num.add(7);
        num.add(3); num.add(4);num.add(1);num.add(2);
         num1.add(6);
        num1.add(8);
        num1.add(3); num1.add(4);num1.add(1);num1.add(2);
            System.out.println(num.containsAll(num1));
            // retainAll return the intersection of num1
             System.out.println(num.retainAll(num1));
             // removeAll return the difference of num1
              System.out.println(num.removeAll(num1));
        }
    }