import java.util.*;
public class Stack1{
    public static void main(String []args){
        Stack<Integer>st=new Stack<>();
        //Insertion of stack
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        System.out.println(""+st);
        //removing the element
        st.pop();
        System.out.println(st);
        //Accesing top element
        st.peek();
        System.out.println(""+st.peek());
    }
}
class Abhi{
    static void fun1(){
        //creating String stack
         Stack<String>st=new Stack<>();
         //Adding the String name.
         st.push("Abhishek");
         st.push("Ankit");
         st.push("Zaid");
         st.push("Vinit");
         st.push("Yash");
         System.out.println(st);
         //removing the String name element
         st.pop();
         System.out.println(st);
         //Adding the String name at the buttom of the stack.
         st.add(0, "AbhishekK");
         System.out.println(st);
         //Accessing the top element
         System.out.println(st.peek());
    }
}