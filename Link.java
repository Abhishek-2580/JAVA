import java.util.*;
public class Link{
    public static void main(String[] args){
        //creation of LInked list
    LinkedList<Integer>list=new LinkedList<>();
    //Insertion of linkedlist
    list.add(4);
    list.add(3);
    list.add(2);
    list.add(1);
    for(int i=0;i<list.size();i++){
         System.out.println(list.get(i));
    }
     System.out.print(list);
    //Deletion of linked list
    list.remove(2);
    System.out.println(list);
    //updation in linkedlist
    list.set(1,6);
    System.out.println(list);
    //Accessing the linked list
    System.out.println(list.get(1));
    }
}