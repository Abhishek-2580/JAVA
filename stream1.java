import java.util.*;
class stream1{
	public static void main(String []args){
		List<Integer>number=List.of(1,2,3,4,5,6);
		System.out.println("Keeping only the even numbers");
		//convey belt start
		number.stream()
		//intermediate operation
		.filter(n->n%2==0)
		//terminal operation
	    .forEach(System.out::println);
	}
}
