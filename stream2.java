import java.util.stream.Collectors;
import java.util.List;
class stream2{
	public static void main(String []args){
		//source data
		List<String>rawData=List.of("apple","banana","kiwi","grapes","orange");
		//we have created a new list for holding the 
		List<String>onlyAwords=rawData.stream()
		//intermediate operations
		.filter(word->word.startsWith("a"))
		.collect(Collectors.toList());
		System.out.println("Original list:"+rawData);
		System.out.println("new list:"+onlyAwords);
	}
}