import java.util.*;
public class Arraylist_{
	public static void main(String []args){
		List<Integer>number=new ArrayList<>();
		number.add(1);
		number.add(3);
		number.add(6);
		number.add(2);
		System.out.println(number);
		Collections.sort(number);
		System.out.println(number);
	}
}

