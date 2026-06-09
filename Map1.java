import java.util.*;
public class Map1 {
    public static void main(String []args){
        Map<Integer,String>student=new HashMap<>();
        student.put(12,"Abhishek");
        student.put(140,"Abhi");
        student.put(128,"Ankit");
        student.put(88,"Zaid");
        student.put(182,"Vinit");
        System.out.println(student); 
        student.put(140,"Sah");
        System.out.println(student);
        System.out.println(student.get(140));
        //iterating the map
        for(Map.Entry<Integer,String>map:student.entrySet()){
            System.out.println("the key is "+map.getKey()+" and the value is "+map.getValue());
        }
        List<Integer>list1=new ArrayList<>(Arrays.asList(1,2,3,4,54,3,2,2,1,1,1,1,2,3,4,4));
        Map<Integer,Integer>num1=new HashMap<>();
        for(int i:list1){
            if(num1.containsKey(i)==true){
                int n=num1.get(i);
                num1.put(i,n+1);
            }
            else{
                num1.put(i,1);
            }
        }
        System.out.println(num1);
    }
}
